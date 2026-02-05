/*package com.sofzenix.apmsofzenix.entity;


import jakarta.persistence.*;
import java.time.LocalDate;


@Entity
public class Task {


@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


private String title;
private String status;
private LocalDate dueDate;


@ManyToOne
private Project project;


@ManyToOne
private User assignedTo;


public Task() {}


public Long getId() { return id; }
public void setId(Long id) { this.id = id; }


public String getTitle() { return title; }
public void setTitle(String title) { this.title = title; }


public String getStatus() { return status; }
public void setStatus(String status) { this.status = status; }


public LocalDate getDueDate() { return dueDate; }
public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }


public Project getProject() { return project; }
public void setProject(Project project) { this.project = project; }


public User getAssignedTo() { return assignedTo; }
public void setAssignedTo(User assignedTo) { this.assignedTo = assignedTo; }
}

*/

package com.sofzenix.apmsofzenix.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String status;

    @ManyToOne
    @JoinColumn(name = "project_id")
    private Project project;
   
    @ManyToOne
    @JoinColumn(name = "assigned_to")
    private User assignedTo;

    public Task() {}

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getStatus() {
        return status;
    }

    public Project getProject() {
        return project;
    }

    public User getAssignedTo() {
        return assignedTo;
    }

    public void setId(Long id) {
        this.id = id;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public void setAssignedTo(User assignedTo) {
        this.assignedTo = assignedTo;
    }

	
	private Long assignedUserId;
	public Long getAssignedUserId() {
	    return assignedUserId;
	}

	public void setAssignedUserId(Long assignedUserId) {
	    this.assignedUserId = assignedUserId;
	}
	
	private LocalDate dueDate;

	private String priority;
	public LocalDate getDueDate() {
	    return dueDate;
	}

	public void setDueDate(LocalDate dueDate) {
	    this.dueDate = dueDate;
	}

	public String getPriority() {
	    return priority;
	}

	public void setPriority(String priority) {
	    this.priority = priority;
	}
	
	private String fileName;

    private String fileType;

    @Lob
    @Column(length = 5000000)
    private byte[] fileData;


    // ===== getters setters =====

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }

    public String getFileType() { return fileType; }
    public void setFileType(String fileType) { this.fileType = fileType; }

    public byte[] getFileData() { return fileData; }
    public void setFileData(byte[] fileData) { this.fileData = fileData; }
  
    @Column(name = "attachment_name")
    private String attachmentName;

    @Column(name = "attachment_path")
    private String attachmentPath;

    @Column(name = "attachment_type")
    private String attachmentType;

    public String getAttachmentName() {
        return attachmentName;
    }

    public void setAttachmentName(String attachmentName) {
        this.attachmentName = attachmentName;
    }
   
   
    public String getAttachmentType() {
		return attachmentType;
	}

	public void setAttachmentType(String attachmentType) {
		this.attachmentType = attachmentType;
	}


	public String getAttachmentPath() {
		return attachmentPath;
	}

	public void setAttachmentPath(String attachmentPath) {
		this.attachmentPath = attachmentPath;
	}
	 // ===== NEW FIELD FOR ESCALATION =====
    private boolean escalated = false;

    // ===== GETTER & SETTER =====
    public boolean isEscalated() {
        return escalated;
    }

    public void setEscalated(boolean escalated) {
        this.escalated = escalated;
    }

	
  
	



    

    
     
}
