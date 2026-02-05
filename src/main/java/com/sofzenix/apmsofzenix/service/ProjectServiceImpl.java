package com.sofzenix.apmsofzenix.service;

import com.sofzenix.apmsofzenix.entity.Project;
import com.sofzenix.apmsofzenix.entity.Task;
import com.sofzenix.apmsofzenix.entity.User;
import com.sofzenix.apmsofzenix.repository.ProjectRepository;
import com.sofzenix.apmsofzenix.repository.TaskRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository repository;

    public ProjectServiceImpl(ProjectRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Project> getAll() {
        return repository.findAll();
    }

    //@Override
    //public Project create(Project project) {
      //  return repository.save(project);
   // }

    @Override
    public Project getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
    
    @Autowired
    private ProjectRepository repo;

    public List<Project> getProjectsForUser(User user) {

        String role = user.getRole();

        if (role.equals("ADMIN") || role.equals("MANAGER")) {
            return repo.findAll();
        }

        if (role.equals("LEAD")) {
            return repo.findByManagerId(user.getId());
        }

        return List.of(); // others none
    }
    
        @Autowired
        private EmailService emailService;

       /* @Override
        public Project create(Project project) {

            Project saved = repo.save(project);

            // ✅ EMAIL HERE
            if (saved.getManager() != null) {
                emailService.sendProjectCreatedEmail(
                        saved.getManager().getEmail(),
                        saved.getName()
                );
            }

            return saved;
        }*/
        @Autowired
        private ProjectRepository projectRepository;
        @Override
        public Project create(Project project) {

            Project saved = projectRepository.save(project);

            emailService.sendEmail(
                    saved.getManager().getEmail(),
                    "Project Created",
                    "Project " + saved.getName() + " created successfully!"
            );

            return saved;
        }
        
        private TaskRepository taskRepository;
        @Scheduled(cron = "0 30 9 * * ?")
        public void checkProjectDelay() {

            List<Project> projects = projectRepository.findAll();

            for (Project p : projects) {

                List<Task> tasks = taskRepository.findByProjectId(p.getId());

                long total = tasks.size();

                long pending = tasks.stream()
                        .filter(t -> !"DONE".equals(t.getStatus()))
                        .count();

                if (total > 0) {

                    double percent = (pending * 100.0) / total;

                    if (percent > 10) {

                        String body =
                                "<h3>⚠ Risk Report</h3>" +
                                "Project: " + p.getName() +
                                "<br>Pending Tasks: " + percent + "%";

                        emailService.sendEmail(
                                p.getManager(),
                                "Project Delay Warning",
                                body
                        );
                    }
                }
            }
        }


    }


