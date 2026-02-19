package taskmanagement.taskapi.Models;

import java.util.Date;

/**
 * This class represents a Task object. A task is a piece of work to be done or undertaken.
 * 
 */
public class Task {
    private long id;                // a unique, auto generated id number
    private String title;           // the title of the task
    private String description;     // a description of the task
    private boolean completion;     // the task's current completion; completed = true, incomplete = false
    private Date dueDate;      // the task's due date
    private String priority;        // the stacks priority: none, low, medium, high, urgent

    /**
     * 
     */
    public Task(long id, String title, String description, Date dueDate, String priority) {
        this.id = id;
        this.title = title;
        this.description = description;
        completion = false;
        this.dueDate = dueDate;
        this.priority = priority;
    } // Task

    /**
     * 
     */
    public Task(long id, String title, String description, Date duDate) {
        this.id = id;
        this.title = title;
        this.description = description;
        completion = false;
        this.dueDate = duDate;
        // this.priority = LOW;
    } // Task

    /**
     * 
     */
    public Task(long id, String title, Date duDate) {
        this.id = id;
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
     * @return
     */
    public void setId(long id) {
        this.id = id;
    } // setId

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
    public Date getDueDate() { 
        return dueDate; 
    } // getDueDate

    /**
     * 
     */
    public void setDueDate(Date dueDate) {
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
