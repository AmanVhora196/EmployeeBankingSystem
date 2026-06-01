package com.ebms.repository;
import com.ebms.model.FraudReport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FraudReportRepository extends JpaRepository<FraudReport, Long> {}
