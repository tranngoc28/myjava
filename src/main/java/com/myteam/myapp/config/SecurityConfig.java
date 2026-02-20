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
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception { //HttpSecurity là Object dùng để cấu hình bảo mật cho các HTTP request

		http
				.csrf(csrf -> csrf.disable())
				.authorizeHttpRequests(auth -> auth
						.anyRequest().permitAll())

				.formLogin(form -> form
						.loginPage("/login") // cho biết Trang login của tôi là GET /login không dùng form mặc định
						.loginProcessingUrl("/login-process") // dẫn đến ULR này để thực hiện authenticate
						.usernameParameter("email") //trong Spring Security mặc định tìm username và password nên mình phải nói cho nó biết username nó tìm đang là email
						.passwordParameter("password")// không cần ghi cũng đc
						.failureUrl("/login?error") // lỗi thì trả về đây
				//						.defaultSuccessUrl("/home", true) //bỏ vì sau đăng nhập thành công tất cả vào home là sai

				//						.successHandler((request, response, authentication) -> { //Biến authentication được Spring tạo sau khi login thành công, nhờ có CustomUserDetailsService trả về UserDetails
				//
				//							var authorities = authentication.getAuthorities(); // lấy danh sách role
				//
				//							if (authorities.stream().anyMatch(a -> a.getAuthority().equals("ROLE_SUPERADMIN") ||
				//									a.getAuthority().equals("ROLE_ADMIN"))) {
				//								response.sendRedirect("/surveys");
				//							} else {
				//								response.sendRedirect("/home");
				//							}
				//
				//						})

				)

				.logout(logout -> logout
						.logoutUrl("/logout")
						.logoutSuccessUrl("/login"))

				//không đủ role Security sẽ forward về /error với mess "アクセス権限がありません。"
				// trường hợp login rồi nhưng không đủ role đưa tới error.html
				.exceptionHandling(ex -> ex
						.accessDeniedPage("/error"));

		return http.build();
	}

	@Bean // mã hóa pw khi đăng ký so sánh pw khi login
	public PasswordEncoder passwordEncoder() { //PasswordEncoder là mã hóa mk
		return new BCryptPasswordEncoder();
	}
}