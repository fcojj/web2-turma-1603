package tech.ada.web2.security;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class WebSecurityConfig {


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            //desabilita protecao contra ataques de clickjacking(permite aplicacoes abrir dentro iframe), pois o H2 não funciona com essa proteção
            .headers(headers -> headers.frameOptions(HeadersConfigurer.FrameOptionsConfig::disable))
            .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // não criará nem usará sessões HTTP para armazenar informações de autenticação.
            .csrf(csfr -> csfr.disable())// desabilita CSRF token no head da requisicao, pois não estamos usando sessões HTTP
            .authorizeHttpRequests( auth -> auth
                    .requestMatchers("/h2-console/**").permitAll() // Permite acesso sem autenticação
                    //.requestMatchers(HttpMethod.GET, "/bancos/**").hasAnyRole("USER","ADMIN") // Exige que o usuário tenha a autoridade "USER" ou "ADMIN" para acessar os endpoints GET de /bancos
                    //.requestMatchers(HttpMethod.POST, "/bancos/**").hasRole("ADMIN") // Exige que o usuário tenha a autoridade "ADMIN" para acessar os endpoints POST de /bancos
                    .anyRequest().authenticated()) // Exige autenticação para o restante das requisições
            .httpBasic(Customizer.withDefaults()); // Habilita Basic Authentication

        return http.build();
    }


    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /*@Bean
    public UserDetailsService userDetailsService() {
        String senhaCrypt = passwordEncoder().encode("qwe123");
        UserDetails adminUser = User.builder().username("admin").password(senhaCrypt).roles("ADMIN").build();
        UserDetails chicoUser = User.builder().username("chico").password(senhaCrypt).roles("USER").build();

//        UserDetails user1 = User.builder()
//                               .username("admin")
//                               //.password("{noop}qwe123") //desativar criptografia ao armazenar senha
//                               //.password(password) // Senha criptografada pelo BCrypt
//                               .roles("ADMIN")
//                               .build();

        return new InMemoryUserDetailsManager(adminUser, chicoUser);
    }*/

    // info de conexao com o banco de dados
    @Autowired
    private DataSource dataSource;


    @Bean
    public UserDetailsService userDetailsService() {
        var jdbcUserDetails = new JdbcUserDetailsManager();
        jdbcUserDetails.setDataSource(dataSource);

        jdbcUserDetails.setUsersByUsernameQuery("SELECT username, password, enabled FROM users WHERE username = ?");
        jdbcUserDetails.setAuthoritiesByUsernameQuery("SELECT username, authority FROM authorities WHERE username = ?");

        return jdbcUserDetails;
    }

}