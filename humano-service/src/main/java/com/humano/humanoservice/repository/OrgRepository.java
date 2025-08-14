package com.humano.humanoservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.humano.ampojo.entity.Org;

@Repository
public interface OrgRepository extends JpaRepository<Org, Long> {

}
