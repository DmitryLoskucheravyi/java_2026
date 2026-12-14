package com.education.ztu.spring.service;

import com.education.ztu.spring.component.TodoValidator;
import com.education.ztu.spring.entity.TodoItem;
import com.education.ztu.spring.exception.TodoNotFoundException;
import com.education.ztu.spring.respository.TodoItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class TodoService {

    private final TodoItemRepository todoItemRepository;
    private final TodoValidator validator;
    private final Clock clock;
    private final DateTimeFormatter timeFormatter;

    public TodoService(TodoItemRepository todoItemRepository, TodoValidator validator,
                       Clock clock, DateTimeFormatter timeFormatter) {
        this.todoItemRepository = todoItemRepository;
        this.validator = validator;
        this.clock = clock;
        this.timeFormatter = timeFormatter;
    }

    public List<TodoItem> getAllTodoItems() {
        Iterable<TodoItem> itemsIterator = todoItemRepository.findAll();
        return StreamSupport.stream(itemsIterator.spliterator(), false)
                .collect(Collectors.toList());
    }

    public List<TodoItem> getTodoItemsByStatus(boolean completed) {
        return todoItemRepository.findAllWhereCompleted(completed);
    }

    /** @throws TodoNotFoundException якщо завдання немає */
    public TodoItem getById(Long id) {
        return todoItemRepository.findById(id)
                .orElseThrow(() -> new TodoNotFoundException(id));
    }

    public void saveTodoItem(TodoItem todoItem) {
        todoItem.setData(validator.normalize(todoItem.getData()));
        todoItem.setCompleted(todoItem.getCompleted()); // null -> false, інакше в БД потрапить NULL
        todoItemRepository.save(todoItem);
    }

    /** Оновлює текст і статус: save() для сутності з id виконує UPDATE. */
    @Transactional
    public TodoItem updateTodoItem(Long id, TodoItem form) {
        TodoItem item = getById(id);
        item.setData(validator.normalize(form.getData()));
        item.setCompleted(form.getCompleted());
        return todoItemRepository.save(item);
    }

    @Transactional
    public TodoItem deleteTodoItem(Long id) {
        TodoItem item = getById(id);
        todoItemRepository.deleteTodoItemById(id);
        return item;
    }

    /** Змінює статус на протилежний окремим UPDATE-запитом. */
    @Transactional
    public TodoItem toggleStatus(Long id) {
        TodoItem item = getById(id);
        item.setCompleted(!item.getCompleted());
        todoItemRepository.updateStatus(id, item.getCompleted());
        return item;
    }

    /** Повідомлення для користувача з часом виконання дії. */
    public String message(String action, TodoItem item) {
        return String.format("%s о %s: «%s»", action, LocalTime.now(clock).format(timeFormatter), item.getData());
    }
}
