package org.example.heophim.config;

import org.example.heophim.entity.UserRole;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SecurityConfig extends WebSecurityConfigurerAdapter {
    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.csrf()
            .disable()
            .authorizeRequests()
            .antMatchers(HttpMethod.POST, "/api/v1/register").permitAll()
            .antMatchers(HttpMethod.GET,
                "/api/v1/categories",
                "/api/v1/films"
            ).permitAll()
            .antMatchers(HttpMethod.POST,
                "/api/v1/categories",
                "/api/v1/films"
            ).hasRole(UserRole.ADMIN.name())
            .anyRequest()
            .authenticated()
            .and()
            .httpBasic();
    }

    @Bean
    public static PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
