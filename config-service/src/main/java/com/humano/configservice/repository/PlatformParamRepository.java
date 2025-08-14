package com.humano.configservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.humano.ampojo.entity.PlatformParam;

@Repository
public interface PlatformParamRepository extends JpaRepository<PlatformParam, Long> {

	PlatformParam findByParamKey(String emailId);

	List<PlatformParam> findByType(String type);

}
