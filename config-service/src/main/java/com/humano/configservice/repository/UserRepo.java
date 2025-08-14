package com.humano.configservice.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.humano.ampojo.entity.User;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {

	User findByEmail(String email);

	Optional<User> findByMobile(String username);

	Optional<User> findByUuid(String username);
}
