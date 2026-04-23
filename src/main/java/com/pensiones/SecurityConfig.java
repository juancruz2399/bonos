package com.pensiones;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import org.springframework.security.web.csrf.CsrfTokenRequestAttributeHandler;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;

import com.pensiones.Security.UserDetailsServiceImpl;

import jakarta.servlet.http.HttpServletResponse;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Autowired
    private UserDetailsServiceImpl userDetailsService;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http

            /* ==========================================================
             * CSRF — OWASP A01 / CWE-352
             * ========================================================== */
	        .csrf(csrf -> csrf
	        	    .csrfTokenRepository(
	        	        CookieCsrfTokenRepository.withHttpOnlyFalse()
	        	    )
	        	    .csrfTokenRequestHandler(
	        	        new CsrfTokenRequestAttributeHandler()
	        	    )
	        	    
	        	)


            /* ==========================================================
             * AUTORIZACIÓN — OWASP A01
             * ========================================================== */
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(
                    "/login",
                    "/logout",
                    "/css/**",
                    "/js/**",
                    "/public/**"
                ).permitAll()
                .anyRequest().authenticated()
            )

            /* ==========================================================
             * LOGIN HÍBRIDO (HTML + FETCH)
             * OWASP A07 / CWE-287
             * ========================================================== */
            .formLogin(form -> form
                .loginPage("/login")

                .successHandler((request, response, authentication) -> {
                    boolean ajax =
                        "XMLHttpRequest".equals(
                            request.getHeader("X-Requested-With")
                        );

                    if (ajax) {
                        response.setStatus(HttpServletResponse.SC_OK);
                        response.setContentType("application/json");
                        response.getWriter()
                            .write("{\"redirect\":\"/home\"}");
                    } else {
                        response.sendRedirect("/home");
                    }
                })

                .failureHandler((request, response, exception) -> {
                    boolean ajax =
                        "XMLHttpRequest".equals(
                            request.getHeader("X-Requested-With")
                        );

                    if (ajax) {
                        response.setStatus(
                            HttpServletResponse.SC_UNAUTHORIZED
                        );
                        response.setContentType("application/json");
                        response.getWriter()
                            .write("{\"error\":\"Credenciales inválidas\"}");
                    } else {
                        response.sendRedirect("/login?error");
                    }
                })

                .permitAll()
            )
            .exceptionHandling(ex -> ex
                    .accessDeniedPage("/error-403")
                )

            /* ==========================================================
             * LOGOUT — OWASP A02 / CWE-384
             * ========================================================== */
            .logout(logout -> logout
                .logoutUrl("/logout")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID", "XSRF-TOKEN")
                .logoutSuccessUrl("/login?logout")
            )

            /* ==========================================================
             * SESSION MANAGEMENT — OWASP A02
             * ========================================================== */
            .sessionManagement(session -> session
                .sessionFixation().migrateSession()
                .maximumSessions(1)
                .maxSessionsPreventsLogin(true)
            )

            /* ==========================================================
             * SECURITY HEADERS — OWASP A05 / CWE-693
             * ========================================================== */
            .headers(headers -> headers

                // XSS protection moderna (CSP reemplaza X-XSS-Protection)
                .xssProtection(xss -> xss.disable())

                // Clickjacking
                .frameOptions(frame -> frame.deny())

                // HSTS — MITM protection
                .httpStrictTransportSecurity(hsts -> hsts
                    .includeSubDomains(true)
                    .maxAgeInSeconds(31536000)
                )

                // Content Security Policy — OWASP A03 / CWE-79
                .contentSecurityPolicy(csp -> csp
            	    .policyDirectives(
            	        "default-src 'self'; " +

            	        "style-src 'self' 'unsafe-inline' " +
            	   
            	        "https://cdn.tailwindcss.com; " +

            	        "script-src 'self' 'unsafe-inline' " +
            	     
            	        "https://cdn.tailwindcss.com " 
            	     
            	    )
            	)

            );

        return http.build();
    }



    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
