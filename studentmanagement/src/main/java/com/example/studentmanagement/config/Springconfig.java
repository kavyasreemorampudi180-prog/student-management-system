package com.example.studentmanagement.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import com.example.studentmanagement.security.CustomUserDetailsService;


@Configuration
@EnableWebSecurity
public class Springconfig {
	 private final CustomUserDetailsService userDetailsService;

	    public Springconfig(CustomUserDetailsService userDetailsService) {
	        this.userDetailsService = userDetailsService;
	    }

	    private static final String[] PUBLIC_PATH = {
	            "/login",
	            "/css/**",
	            "/js/**",
	            "/images/**",
	            "/register/**",
	            "/error"
	    };

	    @Bean
	    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

	        http.authenticationProvider(authenticationProvider());

	        http
	            .authorizeHttpRequests(auth -> auth
	                .requestMatchers(PUBLIC_PATH).permitAll()

	                .requestMatchers("/dashboard").hasAnyRole("ADMIN","USER")

	                .requestMatchers("/course/**").hasRole("ADMIN")
	                .requestMatchers("/students/**").hasRole("ADMIN")

	                .requestMatchers("/enrolled-students/**").hasRole("ADMIN")
	                .requestMatchers("/enroll-to-course/**").hasRole("ADMIN")
	                
	                

	                .anyRequest().authenticated()
	            )
	            .formLogin(form -> form
	                .loginPage("/login")
	                .loginProcessingUrl("/login")
	                .defaultSuccessUrl("/dashboard", true)
	                .permitAll()
	            )
	            .logout(logout -> logout
	                .logoutUrl("/logout")
	                .logoutSuccessUrl("/login?logout")
	                .invalidateHttpSession(true)
	                .clearAuthentication(true)
	                .deleteCookies("JSESSIONID")
	                .permitAll()
	            );

	        return http.build();
	    }

	    @Bean
	    public DaoAuthenticationProvider authenticationProvider() {
	        DaoAuthenticationProvider auth = new DaoAuthenticationProvider();
	        auth.setUserDetailsService(userDetailsService);
	        auth.setPasswordEncoder(passwordEncoder());
	        return auth;
	    }

	    @Bean
	    public PasswordEncoder passwordEncoder() {
	        return new BCryptPasswordEncoder();
	    }
	}