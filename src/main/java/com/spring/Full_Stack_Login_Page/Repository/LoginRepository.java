package com.spring.Full_Stack_Login_Page.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spring.Full_Stack_Login_Page.Entity.LoginEntity;

@Repository
public interface LoginRepository extends JpaRepository<LoginEntity, Integer> {

	public boolean existsByEmail(String email);
	public LoginEntity findByEmail(String email);
}
