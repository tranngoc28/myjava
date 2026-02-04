package com.myteam.myapp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.myteam.myapp.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
	Optional<User> findByEmail(String email);

	//	@Query("SELECT u FROM User u WHERE u.role IN ('admin', 'super_admin')")
	//	List<User> findAdminUsers();
	//
	@Query("SELECT u FROM User u WHERE u.role IN ('admin', 'super_admin') AND u.deletedFlg = false")
	List<User> findAdminUsers();
}
