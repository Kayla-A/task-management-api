package taskmanagement.taskapi.Controllers;

import taskmanagement.taskapi.Models.Task;
import taskmanagement.taskapi.Services.TaskService;

import java.util.ArrayList;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;




/**
 * 
 */
@RestController
@RequestMapping("/tasks")
public class TaskController {

    /** */
    private final TaskService service;

    /**
     * 
     * @param service
     */
    public TaskController(TaskService service) {
        this.service = service;
    } // TaskController

    /**
     * 
     * @return
     */
    @GetMapping
    public ArrayList<Task> getAllTasks() {
        return service.getAllTasks();
    } // getAllTasks

    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable long id) {
        return service.getTask(id);
    } // getTaskById

    /**
     * 
     * @param task
     * @return
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Task createTask(@RequestBody Task task) {
        return service.createTask(task);
    } // createTask

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable long id, @RequestBody Task task) {
        task.setId(id);
        return service.updateTask(task);
    } // updateTask

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTask(@PathVariable long id) {
        service.deleteTask(id);
    } // deleteTask
    

} // TaskController
