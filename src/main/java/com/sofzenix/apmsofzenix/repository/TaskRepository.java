/*package com.sofzenix.apmsofzenix.repository;


import com.sofzenix.apmsofzenix.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;


public interface TaskRepository extends JpaRepository<Task, Long> {}
*/
package com.sofzenix.apmsofzenix.repository;

import com.sofzenix.apmsofzenix.entity.Task;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    // ✅ add this
    List<Task> findByAssignedTo_Id(Long assignedTo);
    List<Task> findByStatus(String status);
    List<Task> findByAssignedUserId(Long userId);
    Page<Task>findByAssignedUserId(long userId,Pageable pageable);
    //List<Task> findByTaskId(Long taskId);
    //long countByTyTaskId(long taskId);
    List<Task>findByProjectId(long projectId);
    @Query("""
    		SELECT t FROM Task t
    		WHERE
    		(:title IS NULL OR LOWER(t.title) LIKE LOWER(CONCAT('%', :title, '%')))
    		AND (:status IS NULL OR t.status = :status)
    		""")
    		List<Task> searchTasks(
    		        @Param("title") String title,
    		        @Param("status") String status
    		);
   
        List<Task>findByPriority(String priority);
        @Query("""
        	    SELECT t FROM Task t
        	    ORDER BY
        	        CASE
        	            WHEN t.priority = 'HIGH' THEN 1
        	            WHEN t.priority = 'MEDIUM' THEN 2
        	            ELSE 3
        	        END
        	""")
        List<Task> findAllOrderByPriority();
           long countByStatus(String status);
		   List<Task> findByStatusNotAndDueDateBefore(String string, LocalDate now);
		   List<Task> findByAssignedUserIdAndStatusNot(Long id, String string);
}