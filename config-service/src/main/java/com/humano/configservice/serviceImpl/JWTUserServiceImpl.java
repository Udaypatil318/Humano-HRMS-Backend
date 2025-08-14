package com.humano.configservice.serviceImpl;

import java.util.Optional;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.humano.ampojo.entity.User;
import com.humano.configservice.repository.UserRepo;
import com.humano.configservice.service.JWTUserService;

@Service
public class JWTUserServiceImpl implements JWTUserService {

	private UserRepo jwtUserRepository;

	public JWTUserServiceImpl(UserRepo jwtUserRepository) {
		this.jwtUserRepository = jwtUserRepository;
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Optional<User> userOptional = jwtUserRepository.findByUuid(username);

		if (userOptional.isEmpty()) {
			System.out.println("User Not Found");
			throw new UsernameNotFoundException("user not found");
		}
		return userOptional.get();
	}
}
