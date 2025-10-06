package com.example.registration_login.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.registration_login.entity.Role;

public interface RoleRepository extends JpaRepository<Role,Long>{
	Role findByName(String name);

}
