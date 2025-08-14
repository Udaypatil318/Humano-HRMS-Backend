package com.humano.configservice.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.humano.ampojo.entity.Department;

@Repository
public interface DepartmentRepo extends JpaRepository<Department, Long> {

	Optional<Department> findByIdAndIsDeleted(Long id, Boolean b);

}
