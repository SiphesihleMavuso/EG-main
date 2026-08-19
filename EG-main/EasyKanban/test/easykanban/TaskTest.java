/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package easykanban;

import org.junit.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 *
 * @author RC_Student_lab
 */
public class TaskTest {
    
    public TaskTest() {
    }

    @Test
    public void testCheckTaskDescriptionLength() {
        Task task = new Task("Login Feature", "Create Login to authenticate users", "Robyn Harrison", 8, "To Do");
        assertTrue(task.checkTaskDescription());

        task = new Task("Login Feature", "This description is way too long and should fail the validation check.", "Robyn Harrison", 8, "To Do");
        assertFalse(task.checkTaskDescription());
    }

    @Test
    public void testCreateTaskID() {
        Task task = new Task("Login Feature", "Create Login to authenticate users", "Robyn Harrison", 8, "To Do");
        assertEquals("LO:0:SON", task.createTaskID());

        Task task2 = new Task("Add Task Feature", "Create Add Task feature to add task users", "Mike Smith", 10, "Doing");
        assertEquals("AD:1:ITH", task2.createTaskID());
    }

    @Test
    public void testPrintTaskDetails() {
    }

    @Test
    public void testReturnTotalHours() {
        Task[] tasks = new Task[2];
        tasks[0] = new Task("Login Feature", "Create Login to authenticate users", "Robyn Harrison", 8, "To Do");
        tasks[1] = new Task("Add Task Feature", "Create Add Task feature to add task users", "Mike Smith", 10, "Doing");

        assertEquals(18, Task.returnTotalHours(tasks));

        Task[] moreTasks = new Task[5];
        moreTasks[0] = new Task("Task1", "Task1 description", "Dev One", 10, "To Do");
        moreTasks[1] = new Task("Task2", "Task2 description", "Dev Two", 12, "Doing");
        moreTasks[2] = new Task("Task3", "Task3 description", "Dev Three", 55, "Done");
        moreTasks[3] = new Task("Task4", "Task4 description", "Dev Four", 11, "To Do");
        moreTasks[4] = new Task("Task5", "Task5 description", "Dev Five", 1, "Doing");

        assertEquals(89, Task.returnTotalHours(moreTasks));
    }
 
    
}
