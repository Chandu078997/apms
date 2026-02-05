/*package com.sofzenix.apmsofzenix.entity;



import jakarta.persistence.*;
import java.time.LocalDate;


@Entity
public class Project {


@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


private String name;
private String status;
private LocalDate startDate;
private LocalDate endDate;


public Project() {}


public Long getId() { return id; }
public void setId(Long id) { this.id = id; }


public String getName() { return name; }
public void setName(String name) { this.name = name; }


public String getStatus() { return status; }
public void setStatus(String status) { this.status = status; }


public LocalDate getStartDate() { return startDate; }
public void setStartDate(LocalDate startDate) { this.startDate = startDate; }


public LocalDate getEndDate() { return endDate; }
public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
}

*/

package com.sofzenix.apmsofzenix.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "projects")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String status;

    @ManyToOne
    @JoinColumn(name = "created_by")
    private User createdBy;

    public Project() {}

    @ManyToOne
    @JoinColumn(name = "manager_id")
    private User manager;
    public User getManager() { return manager; }
    public void setManager(User manager) { this.manager = manager; }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getStatus() {
        return status;
    }

    public User getCreatedBy() {
        return createdBy;
    }

    public void setId(Long id) {
        this.id = id;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }

    public void setCreatedBy(User createdBy) {
        this.createdBy = createdBy;
    }
    
    @ManyToMany
    @JoinTable(
            name = "project_members",
            joinColumns = @JoinColumn(name = "project_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    private List<User> members = new ArrayList<>();
    public List<User> getMembers() {
        return members;
    }

    public void setMembers(List<User> members) {
        this.members = members;
    }
	

}
