package com.elevage.elevageiot.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.elevage.elevageiot.backend.model.LoginLog;

public interface LoginLogRepository extends JpaRepository<LoginLog, Long> {

}
