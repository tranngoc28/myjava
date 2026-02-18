package com.myteam.myapp.service.security;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.myteam.myapp.entity.User;
import com.myteam.myapp.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService { //Interface này bắt buộc phải có method: loadUserByUsername(String username)↓
	//contructor để nhận userrepository từ spring
	private final UserRepository userRepository;

	public CustomUserDetailsService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@Override
	//Spring gọi khi login
	public UserDetails loadUserByUsername(String email) // vì SecurityConfig có .usernameParameter("email")
			throws UsernameNotFoundException {
		//lấy user từ db
		User user = userRepository.findByEmail(email)
				.orElseThrow(() -> new UsernameNotFoundException("ユーザーが見つかりません。"));

		if (user.isDeletedFlg()) {
			throw new UsernameNotFoundException("無効なユーザーです。");
		}
		//tạo object userdetails
		return org.springframework.security.core.userdetails.User
				.withUsername(user.getEmail()) //tạo object mới chứa username
				.password(user.getPasswordHash())// đưa mk đã mã hóa từ db, spring sẽ tự so sánh
				.authorities( // tạo quyền cho user
						new SimpleGrantedAuthority("ROLE_" + user.getRole().name())) //
				.build(); //tạo object hoàn chỉnh trả về cho spring, sau đó spring ss PW, tạo Authenticaton, lưu vào SecurityContext, tạo Session 
	}
}
