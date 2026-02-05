package com.sofzenix.apmsofzenix.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sofzenix.apmsofzenix.entity.WorkflowRule;

public interface WorkflowRuleRepository
extends JpaRepository<WorkflowRule, Long> {
}

