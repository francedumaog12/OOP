/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.List;
import model.Task;
import model.TaskManager;

/**
 *
 * @author User
 */
public class TaskController {
    private TaskManager manager;

    public TaskController(TaskManager manager) {
        this.manager = manager;
    }
    
    public void setManager(TaskManager manager){
        this.manager = manager;
    }
    public void Register(Task s){
        if (s == null) {
            return;
        }
        if (s.getStudentId() == null) {
            return;
        }
        manager.addStudent(s);
    }
    public void deleteID(String id){
        if (id == null) {
            return;
        }
        manager.deleteStudent(id);
    }
    public void updateId(Task s){
        if (s == null) {
            return;
        }
        manager.updateStudent(s);
    }
    public List<Task> getAllStudent(){
        return manager.getAllStudents();
    }
    public void saveData(){
        manager.saveStudent();
    } 
    public void loadData(){
        manager.loadStudent();
    }
    public TaskManager getManager(){
        return manager;
    }
    public List<Task> sortStudentByName(){
        return manager.bubbleSortByName();
    }
    
}


