package com.sofzenix.apmsofzenix.service;

import com.sofzenix.apmsofzenix.entity.Task;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

public interface TaskService {

    List<Task> getAll();

    Task create(Task task);

    void delete(Long id);

    void updateStatus(Long id, String status);

    List<Task> getTasksForUser(Long userId); // ✅ only declaration

	Task getById(Long id);

	void markDone(Long id);
	
	   

	
}
