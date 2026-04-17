package com.taskmanager;

import com.taskmanager.category.Category;
import com.taskmanager.category.CategoryRepository;
import com.taskmanager.task.Task;
import com.taskmanager.task.TaskRepository;
import com.taskmanager.user.Role;
import com.taskmanager.user.User;
import com.taskmanager.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataSeed implements CommandLineRunner {

    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final TaskRepository taskRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Categorías
        Category trabajo = categoryRepository.save(Category.builder().name("Trabajo").build());
        Category personal = categoryRepository.save(Category.builder().name("Personal").build());
        Category estudios = categoryRepository.save(Category.builder().name("Estudios").build());

        // Admin
        User admin = userRepository.save(User.builder()
                .username("admin")
                .email("admin@taskmanager.com")
                .password(passwordEncoder.encode("admin123"))
                .role(Role.ROLE_ADMIN)
                .build());

        // Usuario normal
        User user1 = userRepository.save(User.builder()
                .username("usuario")
                .email("usuario@taskmanager.com")
                .password(passwordEncoder.encode("usuario123"))
                .role(Role.ROLE_USER)
                .build());

        // Tareas de ejemplo
        taskRepository.save(Task.builder()
                .title("Preparar informe mensual")
                .description("Reunir datos de ventas y elaborar el informe.")
                .completed(false)
                .category(trabajo)
                .user(user1)
                .build());

        taskRepository.save(Task.builder()
                .title("Estudiar Spring Boot")
                .description("Completar los módulos de seguridad y JPA.")
                .completed(true)
                .category(estudios)
                .user(user1)
                .build());

        taskRepository.save(Task.builder()
                .title("Comprar comida")
                .description("Lista: leche, pan, frutas.")
                .completed(false)
                .category(personal)
                .user(user1)
                .build());

        System.out.println("==============================================");
        System.out.println("  Datos iniciales cargados correctamente.");
        System.out.println("  Admin  -> usuario: admin    / pass: admin123");
        System.out.println("  User   -> usuario: usuario  / pass: usuario123");
        System.out.println("==============================================");
    }
}
