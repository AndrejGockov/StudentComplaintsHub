package mk.finki.ukim.studentcomplaintshub.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import mk.finki.ukim.studentcomplaintshub.model.domain.User;
import mk.finki.ukim.studentcomplaintshub.model.enums.Role;
import mk.finki.ukim.studentcomplaintshub.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@AllArgsConstructor
public class SecurityConfig {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    public UserDetailsService userDetailsService() {
        return email -> userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("No user with email: " + email));
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(AbstractHttpConfigurer::disable)
                .headers((headers) -> headers
                        .frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin)
                )
                .authorizeHttpRequests((requests) -> requests
                        .requestMatchers("/", "/login", "/register", "/css/**", "/js/**", "/webjars/**")
                        .permitAll()
                        .requestMatchers("/admin/**").hasRole("Admin")
                        // Only students can make complaints
                        .requestMatchers(HttpMethod.POST, "/complaints").hasRole("Student")
                        .requestMatchers("/complaints/new-complaint").hasRole("Student")
                        // Only staff can make and view responses
                        .requestMatchers(HttpMethod.POST, "/responses/**").hasAnyRole("Professor", "Admin")
                        .requestMatchers("/responses").hasAnyRole("Professor", "Admin")
                        .anyRequest()
                        .authenticated()
                )
                .formLogin((form) -> form
                        .loginPage("/login")
                        .loginProcessingUrl("/login")
                        .usernameParameter("email")
                        .passwordParameter("password")
                        .permitAll()
                        .failureUrl("/login?error=BadCredentials")
                        .defaultSuccessUrl("/complaints", true)
                )
                .logout((logout) -> logout
                        .logoutUrl("/logout")
                        .clearAuthentication(true)
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                        .logoutSuccessUrl("/complaints")
                )
                .exceptionHandling((ex) -> ex
                        .accessDeniedPage("/access_denied")
                )
                .addFilterBefore(redirectIfLoggedInFilter(), UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public OncePerRequestFilter redirectIfLoggedInFilter() {
        return new OncePerRequestFilter() {
            @Override
            protected void doFilterInternal(HttpServletRequest request,
                                            HttpServletResponse response,
                                            FilterChain filterChain) throws ServletException, IOException {
                String uri = request.getRequestURI();
                boolean isAuthPage = uri.equals("/login") || uri.equals("/register");

                if (isAuthPage && "GET".equalsIgnoreCase(request.getMethod()) && isLoggedIn()) {
                    response.sendRedirect("/");
                    return;
                }

                filterChain.doFilter(request, response);
            }

            private boolean isLoggedIn() {
                Authentication auth = SecurityContextHolder.getContext().getAuthentication();
                return auth != null && auth.isAuthenticated()
                        && !(auth instanceof AnonymousAuthenticationToken);
            }
        };
    }

    @Bean
    public CommandLineRunner seedUsers() {
        return args -> {
            createIfMissing("student@gmail.com", "Test", "Student", "student", Role.Student);
            createIfMissing("professor@gmail.com", "Test", "Professor", "professor", Role.Professor);
            createIfMissing("admin@gmail.com", "Test", "Admin", "admin", Role.Admin);
        };
    }

    private void createIfMissing(String email, String firstName, String lastName, String password, Role role) {
        if (userRepository.findByEmail(email).isEmpty()) {
            User user = new User(firstName, lastName, email, passwordEncoder.encode(password), role);
            userRepository.save(user);
        }
    }
}