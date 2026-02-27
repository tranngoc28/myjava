package com.myteam.myapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

//@Configuration
//@EnableWebSecurity
public class SecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		http
		
		.csrf(csrf -> csrf.disable())
        .authorizeHttpRequests(auth -> auth
            .anyRequest().permitAll()
        );
//				.authorizeHttpRequests(auth -> auth
//						.requestMatchers("/auth/**").permitAll()
//						.requestMatchers("/auth/password/**").permitAll()
//						.requestMatchers("/surveys/**").permitAll()
//						.requestMatchers("/login", "/login-process").permitAll()
//						.requestMatchers("/css/**", "/js/**").permitAll()
//						.requestMatchers("/super-admin/**").hasRole("SUPERADMIN")
//						.requestMatchers("/admin/**").hasRole("ADMIN")
//						.requestMatchers("/home/**").hasRole("USER")
//						.anyRequest().authenticated())

//				.formLogin(form -> form
//						.loginPage("/login")
//						.loginProcessingUrl("/login-process")
//						.usernameParameter("email")
//						.passwordParameter("password")
//						.failureUrl("/login?error")
//
//						.successHandler((request, response, authentication) -> {
//							var authorities = authentication.getAuthorities();
//							if (authorities.stream().anyMatch(a -> a.getAuthority().equals("ROLE_SUPERADMIN") ||
//									a.getAuthority().equals("ROLE_ADMIN"))) {
//								response.sendRedirect("/surveys");
//							} else {
//								response.sendRedirect("/home");
//							}
//
//						})
//
//						.permitAll())

				//	≪　　LOGOUT　　≫
//				.logout(logout -> logout
//						.logoutUrl("/logout")
//						.logoutSuccessUrl("/login"))
//
//				// エラーハンドリング403　"アクセス権限がありません。"
//				.exceptionHandling(ex -> ex
//						.accessDeniedPage("/error"));

		return http.build();
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
}
