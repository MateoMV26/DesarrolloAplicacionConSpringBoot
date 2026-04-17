package com.taskmanager.admin;

import com.taskmanager.category.CategoryService;
import com.taskmanager.task.TaskService;
import com.taskmanager.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final TaskService taskService;
    private final CategoryService categoryService;
    private final UserService userService;

    // ── TAREAS ──────────────────────────────────────────────────
    @GetMapping("/task")
    public String tasks(Model model) {
        model.addAttribute("tasks", taskService.findAll());
        return "admin/tasks";
    }

    @PostMapping("/task/{id}/delete")
    public String deleteTask(@PathVariable Long id, RedirectAttributes ra) {
        taskService.delete(id);
        ra.addFlashAttribute("success", "Tarea eliminada.");
        return "redirect:/admin/task";
    }

    // ── CATEGORÍAS ───────────────────────────────────────────────
    @GetMapping("/categories")
    public String categories(Model model) {
        model.addAttribute("categories", categoryService.findAll());
        return "admin/categories";
    }

    @PostMapping("/categories/create")
    public String createCategory(@RequestParam String name, RedirectAttributes ra) {
        if (name == null || name.isBlank()) {
            ra.addFlashAttribute("error", "El nombre de la categoría no puede estar vacío.");
        } else {
            categoryService.create(name.trim());
            ra.addFlashAttribute("success", "Categoría creada.");
        }
        return "redirect:/admin/categories";
    }

    @PostMapping("/categories/{id}/delete")
    public String deleteCategory(@PathVariable Long id, RedirectAttributes ra) {
        categoryService.delete(id);
        ra.addFlashAttribute("success", "Categoría eliminada.");
        return "redirect:/admin/categories";
    }

    // ── USUARIOS ─────────────────────────────────────────────────
    @GetMapping("/user")
    public String users(Model model) {
        model.addAttribute("users", userService.findAll());
        return "admin/users";
    }

    @PostMapping("/user/{id}/promote")
    public String promoteUser(@PathVariable Long id, RedirectAttributes ra) {
        userService.promoteToAdmin(id);
        ra.addFlashAttribute("success", "Usuario promovido a ADMIN.");
        return "redirect:/admin/user";
    }
}
