/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import controller.TaskController;
import javax.swing.SwingUtilities;
import model.TaskManager;


/**
 *
 * @author User
 */
public class Main {
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TaskManager manager = new TaskManager();
            manager.loadStudent();
            TaskController controller = new TaskController(manager);
            MainIDRegistration form = new MainIDRegistration(controller);

            form.addWindowListener(new java.awt.event.WindowAdapter() {
                public void windowClosing(java.awt.event.WindowEvent e) {
                    controller.saveData();
                }
            });
            form.setVisible(true);
        });
    }
}


