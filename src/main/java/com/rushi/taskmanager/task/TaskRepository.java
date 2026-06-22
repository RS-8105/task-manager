package com.rushi.taskmanager.task;

import com.rushi.taskmanager.user.UserEntity;
import org.hibernate.query.SortDirection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TaskRepository extends JpaRepository<TaskEntity, Long> {
    List<TaskEntity> findAllByUser(UserEntity user);
    Optional<TaskEntity> findByUserAndId(UserEntity user , Long id);
    Page<TaskEntity> findByUser(UserEntity user, Pageable pageable);
    Page<TaskEntity> findByUserAndStatus(UserEntity user, TaskStatus status, Pageable pageable);
}
