package com.rushi.taskmanager.task.service;

import com.rushi.taskmanager.GlobalExceptionHandling.TaskNotFoundException;
import com.rushi.taskmanager.task.TaskEntity;
import com.rushi.taskmanager.task.TaskRepository;
import com.rushi.taskmanager.task.TaskStatus;
import com.rushi.taskmanager.task.dto.TaskCreateRequest;
import com.rushi.taskmanager.task.dto.TaskResponse;
import com.rushi.taskmanager.user.UserEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    private UserEntity getCurrentUser() {
        return (UserEntity) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();
    }

    private TaskResponse mapToResponse(TaskEntity task){
        return new TaskResponse(task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getPriority(),
                task.getDueDate()
        );
    }

    public TaskResponse createTask(TaskCreateRequest request){
        UserEntity currentUser = getCurrentUser();
        TaskEntity task = TaskEntity.builder()
                .title(request.title())
                .description(request.description())
                .status(request.status())
                .priority(request.priority())
                .dueDate(request.dueDate())
                .user(currentUser)
                .build();
        taskRepository.save(task);
        return mapToResponse(task);
    }

    public List<TaskResponse> fetchTasks(int page, int size, String sortBy, String direction, TaskStatus status){
        UserEntity currentUser = getCurrentUser();
        Pageable pageable;
        Sort sort;

        if(direction.equalsIgnoreCase("desc") ){
            sort = Sort.by(Sort.Direction.DESC, sortBy);
        }
        else{
            sort = Sort.by(Sort.Direction.ASC, sortBy);
        }
        pageable = PageRequest.of(page, size, sort);

        Page<TaskEntity> taskEntities ;

        if(status == null) {
            taskEntities = taskRepository.findByUser(currentUser, pageable);
        }
        else{
            taskEntities = taskRepository.findByUserAndStatus(currentUser, status, pageable);
        }
        List<TaskEntity> tasks = taskEntities.getContent();

        return tasks.stream().filter(task -> !task.getDeleted())
                .map(task -> mapToResponse(task))
                .toList();
    }

    public TaskResponse fetchTaskById(Long id){
        UserEntity currentUser = getCurrentUser();
        TaskEntity task = taskRepository.findByUserAndId(currentUser, id).orElseThrow(() -> new TaskNotFoundException("Task Not Found!"));
        if(task.getDeleted() == true) throw new TaskNotFoundException("Task Not Found");
        return mapToResponse(task);
    }

    public TaskResponse updateTask(Long id, TaskCreateRequest request){
        UserEntity currentUser = getCurrentUser();
        TaskEntity task = taskRepository.findByUserAndId(currentUser,id).orElseThrow(() -> new TaskNotFoundException("Task Not Found"));;
        task.setTitle(request.title());
        task.setDescription(request.description());
        task.setStatus(request.status());
        task.setPriority(request.priority());
        task.setDueDate(request.dueDate());
        taskRepository.save(task);
        return mapToResponse(task);
    }

    public String deleteTask(Long id){
        UserEntity currentUser = getCurrentUser();
        TaskEntity task = taskRepository.findByUserAndId(currentUser,id).orElseThrow(() -> new TaskNotFoundException("Task Not Found"));
        task.setDeleted(true);
        taskRepository.save(task);
        return "Task Deleted Successfully!";
    }

    public TaskResponse undoDelete(Long id){
        UserEntity currentUser = getCurrentUser();
        TaskEntity task = taskRepository.findByUserAndId(currentUser,id).orElseThrow(() -> new TaskNotFoundException("Task Not Found"));

        task.setDeleted(false);
        taskRepository.save(task);

        return mapToResponse(task);
    }


}
