package tech.ada.web2.security;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class ByCryptPasswordEncoder {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String rawPassword = "qwe123";
        String encodedPassword = encoder.encode(rawPassword);
        System.out.println(encodedPassword);
    }
}