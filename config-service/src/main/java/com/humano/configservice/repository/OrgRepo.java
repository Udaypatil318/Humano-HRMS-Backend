package com.humano.configservice.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.humano.ampojo.entity.Org;

@Repository
public interface OrgRepo extends JpaRepository<Org, Long> {

	Optional<Org> findById(Long orgId);

}
