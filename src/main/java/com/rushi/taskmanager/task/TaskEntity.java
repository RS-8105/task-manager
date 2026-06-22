package com.rushi.taskmanager.task;

import com.rushi.taskmanager.common.audit.AuditableEntity;
import com.rushi.taskmanager.user.UserEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "task_entity")
@NoArgsConstructor
@Getter
@Setter
@AllArgsConstructor
@Builder
public class TaskEntity extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TaskStatus status;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Priority priority;

    private LocalDate dueDate;

    @Column(nullable = false)
    private Boolean deleted = false;

    @ManyToOne
    private UserEntity user;


}
