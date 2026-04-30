package com.security.DaoSecurity.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.security.DaoSecurity.model.Users;

@Repository
public interface userRepository extends JpaRepository<Users, Integer>{
	
	Users findByname(String name);

}
