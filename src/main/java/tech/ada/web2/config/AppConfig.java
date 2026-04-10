package tech.ada.web2.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tech.ada.web2.entity.BancoEntity;

import java.util.List;

@Configuration
public class AppConfig {

    @Bean
    public String meuPrimeiroBean(){
        return "Olá, eu sou um bean!";
    }

    @Bean
    public List<BancoEntity> bancosLoad(){
        return List.of(
                BancoEntity.builder().nome("Banco do Brasil").ispb("00000000").build(),
                BancoEntity.builder().nome("Caixa Econômica Federal").ispb("00360305").build(),
                BancoEntity.builder().nome("Bradesco").ispb("06271464").build(),
                BancoEntity.builder().nome("Itaú").ispb("60701190").build(),
                BancoEntity.builder().nome("Santander").ispb("03300000").build()
        );
    }

}
