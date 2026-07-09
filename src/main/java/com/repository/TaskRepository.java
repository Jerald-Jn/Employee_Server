package com.repository;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.model.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task, String> 
    {
    Page<Task> findByUserIdAndPriorityAndStatus(int userId, String priority, String status,Pageable pageable);
    Page<Task> findByUserIdAndPriority(int userId, String priority, Pageable pageable);
    Page<Task> findByUserIdAndStatus(int userId, String status, Pageable pageable);
    Page<Task> findByUserId(int userId, Pageable pageable);
}
