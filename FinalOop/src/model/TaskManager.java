/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


public class TaskManager {
  

    private HashMap<String, Task> students = new HashMap<>();
    private static final String FILE_PATH = "student.ser";

    public void addStudent(Task s) {
        if (s == null || s.getStudentId() == null) {
            return;
        }

        students.put(s.getStudentId(), s);
        saveStudent();

    }

    public void deleteStudent(String id) {
        if (id == null) {
            return;
        }
        students.remove(id);
        saveStudent();

    }

    public void updateStudent(Task s) {
        if (s == null || s.getStudentId() == null) {
            return;
        }
        if (students.containsKey(s.getStudentId())) {
            students.put(s.getStudentId(), s);
            saveStudent();
        }
    }

    public List<Task> getAllStudents() {
        return new ArrayList<>(students.values()); // Return a copy
    }

    public void saveStudent() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            oos.writeObject(students);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadStudent() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_PATH))) {
            Object obj = ois.readObject();
            if (obj instanceof HashMap) {
                students = (HashMap<String, Task>) obj;
            } else {
                students = new HashMap<>();
            }
        } catch (Exception e) {
            students = new HashMap<>();
        }
    }

    public List<Task> bubbleSortByName() {
        List<Task> sortList = new ArrayList<>(students.values());
        for (int i = 0; i < sortList.size() - 1; i++) {
            for (int j = 0; j < sortList.size() - i - 1; j++) {
                Task s1 = sortList.get(j);
                Task s2 = sortList.get(j + i);

                if (s1.getName().compareToIgnoreCase(s2.getName()) > 0) {
                    sortList.set(j, s2);
                    sortList.set(j + 1, s1);
                }

            }
        }
        return sortList;
    }

}
