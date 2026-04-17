package com.taskmanager.task;

import com.taskmanager.category.CategoryService;
import com.taskmanager.user.User;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;
    private final CategoryService categoryService;

    @GetMapping
    public String list(@AuthenticationPrincipal User user, Model model) {
        model.addAttribute("tasks", taskService.findByUser(user));
        model.addAttribute("taskDTO", new TaskDTO());
        model.addAttribute("categories", categoryService.findAll());
        return "task/list";
    }

    @PostMapping("/create")
    public String create(@AuthenticationPrincipal User user,
                         @Valid @ModelAttribute TaskDTO taskDTO,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("tasks", taskService.findByUser(user));
            model.addAttribute("categories", categoryService.findAll());
            return "task/list";
        }
        taskService.create(taskDTO, user);
        redirectAttributes.addFlashAttribute("success", "Tarea creada correctamente.");
        return "redirect:/tasks";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id,
                           @AuthenticationPrincipal User user,
                           Model model) {
        Task task = taskService.findById(id);
        if (!task.getUser().getId().equals(user.getId())) {
            return "redirect:/tasks";
        }
        TaskDTO dto = new TaskDTO();
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setCategoryId(task.getCategory() != null ? task.getCategory().getId() : null);
        model.addAttribute("task", task);
        model.addAttribute("taskDTO", dto);
        model.addAttribute("categories", categoryService.findAll());
        return "task/edit";
    }

    @PostMapping("/{id}/edit")
    public String edit(@PathVariable Long id,
                       @AuthenticationPrincipal User user,
                       @Valid @ModelAttribute TaskDTO taskDTO,
                       BindingResult result,
                       Model model,
                       RedirectAttributes redirectAttributes) {
        Task task = taskService.findById(id);
        if (!task.getUser().getId().equals(user.getId())) {
            return "redirect:/tasks";
        }
        if (result.hasErrors()) {
            model.addAttribute("task", task);
            model.addAttribute("categories", categoryService.findAll());
            return "task/edit";
        }
        taskService.update(id, taskDTO);
        redirectAttributes.addFlashAttribute("success", "Tarea actualizada correctamente.");
        return "redirect:/tasks";
    }

    @PostMapping("/{id}/toggle")
    public String toggle(@PathVariable Long id,
                         @AuthenticationPrincipal User user,
                         RedirectAttributes redirectAttributes) {
        Task task = taskService.findById(id);
        if (task.getUser().getId().equals(user.getId())) {
            taskService.toggleComplete(id);
        }
        return "redirect:/tasks";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id,
                         @AuthenticationPrincipal User user,
                         RedirectAttributes redirectAttributes) {
        Task task = taskService.findById(id);
        if (task.getUser().getId().equals(user.getId())) {
            taskService.delete(id);
            redirectAttributes.addFlashAttribute("success", "Tarea eliminada correctamente.");
        }
        return "redirect:/tasks";
    }
}
