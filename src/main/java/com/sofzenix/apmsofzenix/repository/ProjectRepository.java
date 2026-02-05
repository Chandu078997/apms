package com.sofzenix.apmsofzenix.repository;

import com.sofzenix.apmsofzenix.entity.Project;
import com.sofzenix.apmsofzenix.entity.User;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ProjectRepository extends JpaRepository<Project, Long> {
	List<Project> findByManagerId(Long managerId);

	List<Project> findByMembersContaining(User user);
	@Query("""
			SELECT DISTINCT p FROM Project p
			JOIN Task t ON t.project.id = p.id
			WHERE t.assignedUserId = :userId
			""")
			List<Project> findProjectsByMember(Long userId);

	


}
