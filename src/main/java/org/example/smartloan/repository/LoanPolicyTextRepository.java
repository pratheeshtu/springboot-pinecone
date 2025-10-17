package org.example.smartloan.repository;

import org.example.smartloan.entity.LoanPolicyText;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface LoanPolicyTextRepository extends JpaRepository<LoanPolicyText, Long> {
    @Query("SELECT l FROM LoanPolicyText l WHERE l.policyText LIKE %:keyword%")
    List<LoanPolicyText> findRelevantPolicies(@Param("keyword") String keyword);
}

