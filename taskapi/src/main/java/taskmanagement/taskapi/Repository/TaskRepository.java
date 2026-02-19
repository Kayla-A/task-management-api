package taskmanagement.taskapi.Repository;

import taskmanagement.taskapi.Models.Task;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TaskRepository {
    @Autowired 
    private DataSource dataSource;


    /**
     * 
     * @param task
     * @return
     */
    public TaskRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    } // TaskRepository

    /**
     * Inserts the {@task} into the Tasks instance 
     * @param task the task to be added 
     * @return the added task
     */
    public Task save(Task task) {
        Task saved = null;
        String sql = "INSERT INTO Tasks (title) VALUES (?)";
        try(Connection conn = dataSource.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, task.getTitle());
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                saved = new Task(
                    rs.getLong("id"),
                    rs.getString("title"),
                    rs.getString("description"),
                    rs.getDate("due_date")
                );
            } // if
        } catch(SQLException e) {
            e.printStackTrace();
        } // try-catch
        return saved;
    } // save

    /**
     * 
     * @param task
     * @return
     */
    public boolean update(Task task) {
        int rows = 0;
        String sql = "UPDATE Tasks SET completion = ? WHERE id = ?";
        try(Connection conn = dataSource.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBoolean(1, task.getCompletion());
            ps.setLong(2, task.getId());
            rows = ps.executeUpdate();
        } catch(SQLException e) {
            e.printStackTrace();
        } // try-catch
        return rows > 0;
    } // update

    /**
     * Retrieves the task with the id {@id}
     * @param id the id of the task to find
     * @return the task with id {@id}
     */
    public Task findById(long id) {
        Task task = null;
        String sql = "SELECT id, title, description, due_date FROM Tasks Where id = ?";
        try(Connection conn = dataSource.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                task = new Task(
                    rs.getLong("id"),
                    rs.getString("title"),
                    rs.getString("description"),
                    rs.getDate("due_date")
                );
            } // if
        } catch(SQLException e) {
            e.printStackTrace();
        } // try-catch
        return task;
    } // findById

    /**
     * Returns an {@ArrayList} of all {@Task} objects in the Task table
     * @return an ArrayList of all Tasks in the database
     */
    public ArrayList<Task> findAll() {
        ArrayList<Task> tasks = new ArrayList<>();
        String sql = "SELECT id, title, description, due_date FROM Task";
        try(Connection conn = dataSource.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                Task task = new Task(
                    rs.getLong("id"),
                    rs.getString("title"),
                    rs.getString("description"),
                    rs.getDate("due_date")
                );
                tasks.add(task);
            } // if
        } catch(SQLException e) {
            e.printStackTrace();
        } // try-catch
        return tasks;
    } // findAll

    /**
     * Deletes the task with id {@id} from the Taks table
     * @param id the id of the task to be deleted
     * @return row count for SQL Data Manipulation Language (DML) statement, 0 otherwise
     */
    public boolean deleteById(long id) {
        int row = 0;
        String sql = "DELETE FROM Tasks WHERE id = ?";
        try(Connection conn = dataSource.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            row = ps.executeUpdate();
        } catch(SQLException e) {
            e.printStackTrace();
        } // try-catch
        return row > 0;
    } // deleteById

} // TaskRepository
