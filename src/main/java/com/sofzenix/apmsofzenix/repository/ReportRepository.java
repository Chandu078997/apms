package com.sofzenix.apmsofzenix.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.sofzenix.apmsofzenix.entity.Project;

@Repository
public interface ReportRepository extends JpaRepository<Project, Long> {

    @Query(value = """
        SELECT 
         p.id,
         p.name,
         COUNT(t.id) AS totalTasks,
         SUM(CASE WHEN t.status='DONE' THEN 1 ELSE 0 END) AS completed,
         SUM(CASE WHEN t.status!='DONE' THEN 1 ELSE 0 END) AS pending,
         COALESCE(SUM(ts.hours),0) AS totalHours
        FROM projects p
        LEFT JOIN tasks t ON t.project_id=p.id
        LEFT JOIN timesheet ts ON ts.project_id=p.id
        GROUP BY p.id, p.name
        """, nativeQuery = true)
    List<Object[]> projectSummary();

}
