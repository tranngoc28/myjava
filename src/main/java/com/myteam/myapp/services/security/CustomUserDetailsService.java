package com.myteam.myapp.services.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.myteam.myapp.entity.User;
import com.myteam.myapp.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService { 
	
	private final UserRepository userRepository;

	@Override
	
	public UserDetails loadUserByUsername(String email) 
			throws UsernameNotFoundException {
	
		User user = userRepository.findByEmail(email)
				.orElseThrow(() -> new UsernameNotFoundException("ユーザーが見つかりません。"));

		if (user.isDeletedFlg()) {
			throw new UsernameNotFoundException("無効なユーザーです。");
		}
	
		return new CustomUserDetails(user);

	}
}