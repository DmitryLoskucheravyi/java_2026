package com.education.ztu.spring.controller;

import com.education.ztu.spring.configuration.TodoConfiguration;
import com.education.ztu.spring.entity.TodoItem;
import com.education.ztu.spring.exception.TodoNotFoundException;
import com.education.ztu.spring.service.TodoService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Редагування, видалення та зміна статусу завдань.
 */
@Controller
public class TodoController {

    private final TodoService todoService;
    private final TodoConfiguration todoConfiguration;

    public TodoController(TodoService todoService, TodoConfiguration todoConfiguration) {
        this.todoService = todoService;
        this.todoConfiguration = todoConfiguration;
    }

    /** Сторінка редагування. */
    @GetMapping("/todo/{id}/edit")
    public String editPage(@PathVariable("id") Long id, Model model) {
        model.addAttribute("todo", todoService.getById(id));
        model.addAttribute("title", todoConfiguration.getTitle());
        return "edit";
    }

    /** Збереження змін з форми; поля форми Spring зв'язує з об'єктом TodoItem. */
    @PostMapping("/todo/{id}/edit")
    public String edit(@PathVariable("id") Long id, @ModelAttribute("todo") TodoItem form,
                       RedirectAttributes redirectAttributes) {
        TodoItem item = todoService.updateTodoItem(id, form);
        redirectAttributes.addFlashAttribute("message", todoService.message("Збережено", item));
        return "redirect:/";
    }

    /** DELETE-запит: форма надсилає POST з прихованим полем _method=delete. */
    @DeleteMapping("/todo/{id}")
    public String delete(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        TodoItem item = todoService.deleteTodoItem(id);
        redirectAttributes.addFlashAttribute("message", todoService.message("Видалено", item));
        return "redirect:/";
    }

    @PostMapping("/todo/{id}/toggle")
    public String toggle(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        TodoItem item = todoService.toggleStatus(id);
        String action = item.getCompleted() ? "Виконано" : "Повернуто в роботу";
        redirectAttributes.addFlashAttribute("message", todoService.message(action, item));
        return "redirect:/";
    }

    /** Переадресація всередині сервера: адреса /todo/{id} у браузері не змінюється. */
    @GetMapping("/todo/{id}")
    public String show(@PathVariable("id") Long id) {
        return "forward:/todo/" + id + "/edit";
    }

    /** Фільтр за статусом: параметр запиту ?completed=true|false. */
    @GetMapping("/todo/filter")
    public String filter(@RequestParam("completed") boolean completed, Model model) {
        model.addAttribute("todo", new TodoItem());
        model.addAttribute("title", todoConfiguration.getTitle());
        model.addAttribute("todos", todoService.getTodoItemsByStatus(completed));
        model.addAttribute("filter", completed);
        return "index";
    }

    /** Локальний обробник: діє лише для методів цього контролера. */
    @ExceptionHandler(TodoNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleNotFound(TodoNotFoundException e, Model model) {
        model.addAttribute("status", HttpStatus.NOT_FOUND.value());
        model.addAttribute("error", "Завдання не знайдено");
        model.addAttribute("message", e.getMessage());
        return "error";
    }
}
