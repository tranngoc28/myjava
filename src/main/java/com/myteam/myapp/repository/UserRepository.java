package com.myteam.myapp.repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.myteam.myapp.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {
	Optional<User> findByEmail(String email);
	

	//Data JPAはメソッドからクエリを生成する
	List<User> findByRoleInAndDeletedFlgFalse(Collection<User.Role> roles);
	//	@Query("SELECT u FROM User u WHERE u.role IN :roles AND u.deletedFlg = false")
	//	List<User> findUsersByRoles(@Param("roles") Collection<User.Role> roles);

	List<User> findByRoleAndDeletedFlgFalse(User.Role role);

	List<User> findByUserIdInAndDeletedFlgFalse(Collection<Integer> ids);

	boolean existsByEmailAndDeletedFlgFalse(String email);

}
