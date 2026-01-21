package com.sunbeam.daos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sunbeam.entities.AppUser;

public interface AppUserDao extends JpaRepository<AppUser, Integer> {
	AppUser findByEmail(String email);
}
