package com.booky.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;



@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http.csrf(Customizer.withDefaults())
                .formLogin(f -> f.loginPage("/login")
                        .defaultSuccessUrl("/")
                        .failureUrl("/auth-failed")
                ).authorizeHttpRequests(
                        a -> a.requestMatchers("/").permitAll()
                                .requestMatchers("/login").permitAll()
                                .requestMatchers("/logout").permitAll()
                                .requestMatchers("/signup").permitAll()
                                .requestMatchers("/static/**").permitAll()
                                .requestMatchers("/js/**").permitAll()
                                .requestMatchers("/images/**").permitAll()
                                .requestMatchers("/auth-failed").permitAll()
                                .requestMatchers("/search").permitAll()
                                .requestMatchers("/signup-failed").permitAll()
                                .requestMatchers("/basket/add-item").permitAll()
                                .requestMatchers("/basket/remove-item").authenticated()
                                .requestMatchers("/basket").authenticated()
                                .requestMatchers("/book/**").authenticated()

                ).logout(f -> f.logoutSuccessUrl("/logout"))
                .httpBasic(f -> f.disable())
                .build();
    }

    @Bean
    public PasswordEncoder encoder(){
        return NoOpPasswordEncoder.getInstance();
    }

    @Bean
    public AuthenticationProvider authenticationProvider(PasswordEncoder encoder, UserDetailsService userDetailsService){
        DaoAuthenticationProvider provider =  new DaoAuthenticationProvider();
        provider.setPasswordEncoder(encoder);
        provider.setUserDetailsService(userDetailsService);
        return provider;
    }
}
