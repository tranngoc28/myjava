package com.myteam.myapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration //Báo cho Spring biết đây là class cấu hình (config class)
@EnableWebSecurity //Kích hoạt Spring Security
public class SecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		http
				.authorizeHttpRequests(auth -> auth
						.requestMatchers("/login", "/login-process").permitAll()
						.requestMatchers("/css/**", "/js/**").permitAll()
						.requestMatchers("/super-admin/**").hasRole("SUPERADMIN") // tất cả cái /... sau này sửa cho khớp với URL trong controller
						.requestMatchers("/admin/**").hasRole("ADMIN")
						.requestMatchers("/home/**").hasRole("USER")
						.anyRequest().authenticated())
				.formLogin(form -> form
						.loginPage("/login")
						.loginProcessingUrl("/login-process")
						.usernameParameter("email") //trong Spring Security mặc định tìm username và password nên mình phải nói cho nó biết username nó tìm đang là email
						.passwordParameter("password")
						.failureUrl("/login?error")
						.defaultSuccessUrl("/home", true)
						.permitAll())
				.logout(logout -> logout
						.logoutUrl("/logout")
						.logoutSuccessUrl("/login"))
				//không đủ role Security sẽ forward về /error với mess "アクセス権限がありません。"
				.exceptionHandling(ex -> ex
						.accessDeniedHandler((request, response, accessDeniedException) -> {
							request.setAttribute("message", "アクセス権限がありません。");
							request.getRequestDispatcher("/error")
									.forward(request, response);
						}));
		return http.build();
	}

	@Bean
	public PasswordEncoder passwordEncoder() { //PasswordEncoder là mã hóa mk
		return new BCryptPasswordEncoder();
	}
}
