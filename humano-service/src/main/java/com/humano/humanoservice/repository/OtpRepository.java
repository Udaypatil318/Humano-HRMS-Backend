package com.humano.humanoservice.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.humano.ampojo.entity.Otp;

@Repository
public interface OtpRepository extends JpaRepository<Otp, Long> {

	Optional<Otp> findByUsername(String string);
}
