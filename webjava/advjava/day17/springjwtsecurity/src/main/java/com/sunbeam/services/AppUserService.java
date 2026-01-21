package com.sunbeam.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sunbeam.daos.AppUserDao;
import com.sunbeam.entities.AppUser;

@Transactional
@Service
public class AppUserService implements UserDetailsService {
	@Autowired
	private AppUserDao userDao;
	
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		AppUser appUser = userDao.findByEmail(email);
		if(appUser == null)
			throw new UsernameNotFoundException("No user exists!");
		String role = appUser.getRole();
		//List<SimpleGrantedAuthority> authorities = List.of( new SimpleGrantedAuthority(role) );
		List<GrantedAuthority> authorities = AuthorityUtils.createAuthorityList(role);
		User user = new User(appUser.getEmail(), 
						appUser.getPassword(), 
						authorities);
		return user;
	}
}
