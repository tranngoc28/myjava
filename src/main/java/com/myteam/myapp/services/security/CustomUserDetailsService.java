package com.myteam.myapp.services.security;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.myteam.myapp.entity.User;
import com.myteam.myapp.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService { //このInterface は method: loadUserByUsername(String username)↓が必ずある。

	private final UserRepository userRepository;

	public CustomUserDetailsService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@Override

	public UserDetails loadUserByUsername(String email) // SecurityConfig に .usernameParameter("email")を定義したため、Username＝emailをわかる。
			throws UsernameNotFoundException {
		//DB にユーザー情報を取る。
		User user = userRepository.findByEmail(email)
				.orElseThrow(() -> new UsernameNotFoundException("ユーザーが見つかりません。"));

		if (user.isDeletedFlg()) {
			throw new UsernameNotFoundException("無効なユーザーです。");
		}
		// object userdetailsを作成
		return org.springframework.security.core.userdetails.User
				.withUsername(user.getEmail())
				.password(user.getPasswordHash())
				.authorities( //ユーザー権限作成"ROLE_"
						new SimpleGrantedAuthority("ROLE_" + user.getRole().name())) //
				.build(); // object 作成済, Springに出す, PWなど正しいか確認、 Authenticaton　作成,  SecurityContextに保存,  Session形成 
	}
}