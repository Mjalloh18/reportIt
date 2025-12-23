package com.reportit.reportitbackend.repo;

import com.reportit.reportitbackend.model.Report;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReportRepo extends JpaRepository<Report,Long> {
}
