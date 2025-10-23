package com.mourao.task_manager.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.mourao.task_manager.model.TaskEntity;
import com.mourao.task_manager.repository.TaskRepository;

@Service
public class TaskService {
    private TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }
    
    public TaskEntity create(TaskEntity task) {
        return taskRepository.save(task);
    }
    
    public List<TaskEntity> listAll() {
        return taskRepository.findAll();
    }
    
    public Optional<TaskEntity> listById(Long id) {
        return taskRepository.findById(id);
    }
    
    public TaskEntity update(Long id, TaskEntity taskDetails) {
        Optional<TaskEntity> optionalTask = taskRepository.findById(id);
        
        if (optionalTask.isPresent()) {
            TaskEntity existingTask = optionalTask.get();
            existingTask.setNome(taskDetails.getNome());
            existingTask.setDescricao(taskDetails.getDescricao());
            existingTask.setDataEntrega(taskDetails.getDataEntrega());
            existingTask.setResponsavel(taskDetails.getResponsavel());
            
            return taskRepository.save(existingTask);
        } else {
            throw new RuntimeException("Task não encontrada com o ID: " + id);
        }
    }
    
    public void delete(Long id) {
        Optional<TaskEntity> optionalTask = taskRepository.findById(id);
        
        if (optionalTask.isPresent()) {
            taskRepository.deleteById(id);
        } else {
            throw new RuntimeException("Task não encontrada com o ID: " + id);
        }
    }
    
    public boolean taskExists(Long id) {
        return taskRepository.existsById(id);
    }
}