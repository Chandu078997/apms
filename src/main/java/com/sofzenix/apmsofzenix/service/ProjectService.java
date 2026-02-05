package com.sofzenix.apmsofzenix.service;

import com.sofzenix.apmsofzenix.entity.Project;
import com.sofzenix.apmsofzenix.entity.User;

import java.util.List;

public interface ProjectService {

    List<Project> getAll();

    Project create(Project project);

    Project getById(Long id);

    void delete(Long id);
    List<Project> getProjectsForUser(User user);

}
