package taskmanagement.taskapi.Models;

import java.time.LocalDate;

/**
 * This class represents a Task object. A task is a piece of work to be done or undertaken.
 * 
 */
public class Task {
    private long id;                // a unique, auto generated id number
    private String title;           // the title of the task
    private String description;     // a description of the task
    private boolean completion;     // the task's current completion; completed = true, incomplete = false
    private LocalDate dueDate;      // the task's due date
    private String priority;        // the stacks priority: none, low, medium high, urgent

    /**
     * 
     */
    public Task(String title, String description, LocalDate dueDate, String priority) {
        // auto increment id
        this.title = title;
        this.description = description;
        completion = false;
        this.dueDate = dueDate;
        this.priority = priority;
    } // Task

    /**
     * 
     */
    public Task(String title, String description, LocalDate duDate) {
        // auto increment id
        this.title = title;
        this.description = description;
        completion = false;
        this.dueDate = duDate;
        // this.priority = LOW;
    } // Task

    /**
     * 
     */
    public Task(String title, LocalDate duDate) {
        // auto increment id
        this.title = title;
        this.description = "";
        completion = false;
        this.dueDate = duDate;
        // this.priority = LOW;
    } // Task

    /**
     * 
     */
    public long getId() { 
        return id; 
    } // getId

    /**
     * 
     */
    public String getTitle() { 
        return title; 
    } // getTitle

    /**
     * 
     */
    public void setTitle(String title) { 
        this.title = title;
    } // setTitle

    /**
     * 
     */
    public String getDescription() { 
        return description; 
    } // getDescription

    /**
     * 
     */
    public void setDescription(String description) {
        this.description = description; 
    } // setDescription

    /**
     * 
     */
    public boolean getCompletion() { 
        return completion; 
    } // getCompletion

    /**
     * 
     */
    public void setCompletion(boolean completion) { 
        this.completion = completion; 
    } // setCompletion

    /**
     * 
     */
    public LocalDate getDueDate() { 
        return dueDate; 
    } // getDueDate

    /**
     * 
     */
    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    } // setDueDate

    /**
     * 
     */
    public String getPrioority() {
        return priority;
    } // getPriority

    /**
     * 
     */
    public void setPriority(String priority) {
        this.priority = priority;
    } // setPriority

} // Task
