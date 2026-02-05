package com.sofzenix.apmsofzenix.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sofzenix.apmsofzenix.entity.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    List<Comment> findByTask_IdOrderByCreatedAtAsc(Long taskId);

}
