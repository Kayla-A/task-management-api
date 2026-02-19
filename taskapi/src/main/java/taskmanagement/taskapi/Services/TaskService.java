package taskmanagement.taskapi.Services;

import taskmanagement.taskapi.Models.Task;
import taskmanagement.taskapi.Repository.TaskRepository;
import java.util.ArrayList;

import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

/**
 * 
 */
@Service
public class TaskService {
    
    /** */
    TaskRepository repository;

    /**
     * Creates and instantiates a new TaskService object.
     * @param repository
     */
    public TaskService(TaskRepository repository) {
        this.repository = repository;
    } // TaskService

    /**
     * Creates a new task.
     * @param task
     * @return
     */
    public Task createTask(Task task) {
        return repository.save(task);
    } // createTask

    /**
     * Returns the taks with the associated {@id}.
     * @param id
     * @return
     */
    public Task getTask(long id) {
        return repository.findById(id);
    } // getTask

    /**
     * Returns all tasks in the database.
     * @return
     */
    public ArrayList<Task> getAllTasks() {
        return repository.findAll();
    } // getAllTasks

    /**
     * Updates the given task in the database.
     * @param id
     * @param task
     * @return 
     */
    public Task updateTask(Task task) {
        if(!repository.update(task)) {
            throw new NoSuchElementException("Task not found.");
        } // if
        return task;
    } // updateTask

    /**
     * Removes the task with the given {@id} from the database.
     * @param id
     */
    public void deleteTask(long id) {
        if(!repository.deleteById(id)) {
            throw new NoSuchElementException("The task with id: " + id + " was not found.");
        } // if
    } // deleteTask

} // TaskService 
