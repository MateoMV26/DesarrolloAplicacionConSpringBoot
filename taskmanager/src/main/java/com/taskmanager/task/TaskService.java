package com.taskmanager.task;

import com.taskmanager.category.Category;
import com.taskmanager.category.CategoryRepository;
import com.taskmanager.user.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final CategoryRepository categoryRepository;

    public List<Task> findByUser(User user) {
        return taskRepository.findByUser(user);
    }

    public List<Task> findAll() {
        return taskRepository.findAll();
    }

    public Task findById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tarea no encontrada"));
    }

    public void create(TaskDTO dto, User user) {
        Category category = dto.getCategoryId() != null
                ? categoryRepository.findById(dto.getCategoryId()).orElse(null)
                : null;
        Task task = Task.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .completed(false)
                .category(category)
                .user(user)
                .build();
        taskRepository.save(task);
    }

    public void update(Long id, TaskDTO dto) {
        Task task = findById(id);
        Category category = dto.getCategoryId() != null
                ? categoryRepository.findById(dto.getCategoryId()).orElse(null)
                : null;
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setCategory(category);
        taskRepository.save(task);
    }

    public void toggleComplete(Long id) {
        Task task = findById(id);
        task.setCompleted(!task.isCompleted());
        taskRepository.save(task);
    }

    public void delete(Long id) {
        taskRepository.deleteById(id);
    }
}
