package com.luis.cursospringboot.portfolio.myportfoliobackend.config;

import com.luis.cursospringboot.portfolio.myportfoliobackend.service.IUserDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@RequiredArgsConstructor
public class WebSecurityConfig {

    private final IUserDetailsService userDetailsService;

    //!Cadena de filtros de seguridad
    //!Es una politica de acceso
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) {
        http
                //!Es un ataque donde el usuario puede ser engañado
                .authorizeHttpRequests(auth ->
                auth.requestMatchers( "/education", "/experience", "/skills", "/personal-info", "/projects").authenticated()
                    .requestMatchers("/experience/new", "/experience/save", "/experience/edit/**", "/experience/delete/**").authenticated()
                    .requestMatchers("/skills/new", "/skills/save", "/skills/edit/**", "/skills/delete/**").authenticated()
                    .requestMatchers("/personal-info/create", "/personal-info/save", "/personal-info/edit/**").authenticated()
                    .requestMatchers("/projects/new-project", "/projects/save").authenticated()
                    .requestMatchers("/education/new", "/education/save", "/education/edit/**", "/education/delete/**").authenticated()
                    .requestMatchers("/education/personal/**", "/experience/personal/**", "/skills/personal/**").authenticated()
                    .anyRequest().permitAll()
        )
                .formLogin( form ->
                        form.loginPage("/login").permitAll()
                )
                .logout( logout -> logout
                            .logoutUrl("/logout")
                            .logoutSuccessUrl("/login?logout")
                            .invalidateHttpSession( true )
                            .deleteCookies("JSESSIONID")
                            .permitAll()
                );

        return http.build();
    }

//    @Bean
//    public UserDetailsService userDetailsService() {
//        UserDetails user = User.withUsername("admin")
//                .password( passwordEncoder().encode("1234"))
//                .roles("ADMIN")
//                .build();
//        return  new InMemoryUserDetailsManager( user );
//    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    protected void configure(AuthenticationManagerBuilder auth ) throws Exception{
        auth.userDetailsService( userDetailsService ).passwordEncoder( passwordEncoder() );
    }
}

