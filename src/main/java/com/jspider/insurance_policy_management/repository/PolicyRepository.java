package com.jspider.insurance_policy_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jspider.insurance_policy_management.entity.Policy;

@Repository
public interface PolicyRepository extends JpaRepository<Policy , Long> {

}
