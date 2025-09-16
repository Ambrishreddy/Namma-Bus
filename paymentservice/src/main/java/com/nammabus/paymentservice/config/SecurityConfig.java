package com.nammabus.paymentservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;

@SuppressWarnings("deprecation")
@Configuration
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http
            .authorizeRequests()
                .antMatchers("/h2-console/**").permitAll() // allow H2 console
                .antMatchers("/api/**").authenticated()    // secure APIs
            .and()
            .httpBasic() // enable Basic Auth
            .and()
            .csrf().disable() // disable CSRF for H2 console / testing
            .headers().frameOptions().disable(); // allow H2 console frames
    }

    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
        // Define default in-memory user
        auth.inMemoryAuthentication()
                .withUser("admin")
                .password("admin123")
                .roles("ADMIN");
    }

    @SuppressWarnings("deprecation")
    @Bean
    public static NoOpPasswordEncoder passwordEncoder() {
        // plain text passwords for testing
        return (NoOpPasswordEncoder) NoOpPasswordEncoder.getInstance();
    }
}
