package com.humano.humanoservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.humano.ampojo.entity.PasswordHistory;
import com.humano.ampojo.entity.User;

@Repository
public interface PasswordHistoryRepository extends JpaRepository<PasswordHistory, Long> {

	List<PasswordHistory> findTop3ByUserOrderByCreatedDateDesc(User dbUser);

}
