package com.avinash.DemoSessisonThymeleaf.demoSessisonThymeleaf.Security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(auth -> auth.requestMatchers("/login" , "/register","/user/register","/user/saveUser","/user/login").permitAll()
                .requestMatchers("/firstpage","/user/firstpage").hasRole("USER")
                .anyRequest().authenticated())
                .formLogin(form -> form.
                        loginPage("/user/login")
                        .loginProcessingUrl("/authenticateUser")
                        .usernameParameter("email")
                        .passwordParameter("password")
                        .defaultSuccessUrl("/user/firstpage",true)
                        .failureUrl("/user/login?error=true")
                )
                .logout(logout -> logout
                        .logoutSuccessUrl("/user/login?logout=true")
                );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }


}
