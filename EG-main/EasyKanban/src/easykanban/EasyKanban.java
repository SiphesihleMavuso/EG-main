/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package easykanban;
import javax.swing.JOptionPane;
/**
 *
 * @author RC_Student_lab
 */
public class EasyKanban {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Delcarations
    String taskName;
    int taskNumber;
    String taskDescription;
    String developerDetails;
    int taskDuration;
    String taskID;
    String taskStatus;
    int taskCounter = 0;
    
     // Display welcome message
        JOptionPane.showMessageDialog(null, "Welcome to EasyKanban");
        
        // Main loop
        boolean running = true;
        while (running) {
            String menu = JOptionPane.showInputDialog("Select an option:\n1) Add tasks\n2) Show report\n3) Quit");
            switch (menu) {
                case "1":
                    addTasks();
                    break;
                case "2":
                    JOptionPane.showMessageDialog(null, "Coming Soon");
                    break;
                case "3":
                    running = false;
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Invalid option. Please select again.");
                    break;
            }
        }
    }
 public static void addTasks() {
        int numTasks = Integer.parseInt(JOptionPane.showInputDialog("Enter the number of tasks:"));
        Task[] tasks = new Task[numTasks];

        for (int i = 0; i < numTasks; i++) {
            String taskName = JOptionPane.showInputDialog("Enter task name:");
            String taskDescription = JOptionPane.showInputDialog("Enter task description (max 50 chars):");
            if (taskDescription.length() > 50) {
                JOptionPane.showMessageDialog(null, "Please enter a task description of less than 50 characters");
                i--;
                continue;
            }

            String developerDetails = JOptionPane.showInputDialog("Enter developer details (First Last):");
            int taskDuration = Integer.parseInt(JOptionPane.showInputDialog("Enter task duration (hours):"));
            String[] statuses = {"To Do", "Done", "Doing"};
            String taskStatus = (String) JOptionPane.showInputDialog(null, "Select task status", "Task Status", JOptionPane.QUESTION_MESSAGE, null, statuses, statuses[0]);

            tasks[i] = new Task(taskName, taskDescription, developerDetails, taskDuration, taskStatus);
            JOptionPane.showMessageDialog(null, tasks[i].printTaskDetails());
        }

        int totalHours = Task.returnTotalHours(tasks);
        JOptionPane.showMessageDialog(null, "Total hours across all tasks: " + totalHours);
       
    
   }
    
}        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
     
        
        
               
        
        
        
        
        
        
        
 
