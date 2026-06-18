package com.repository;

import java.util.List;

// import org.springframework.data.domain.List;
// import org.springframework.data.domain.Listable;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.model.Task;

public interface TaskRepository extends MongoRepository<Task, String> 
    {
    List<Task> findByUserIdAndPriorityAndStatus(String userId, String priority, String status);
    List<Task> findByUserIdAndPriority(String userId, String priority);
    List<Task> findByUserIdAndStatus(String userId, String status);
    List<Task> findByUserId(String userId);
}
