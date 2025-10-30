/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.time.LocalDate;

/**
 *
 * @author User
 */

public class Task implements Serializable {
    private static final long serialVersionUID = 1L;
    private String studentId;
    private String name;
    private String program;
    private LocalDate dateRegistered;

    
    public Task(String studentId, String name, String program, String date) {
        this.studentId = studentId;
        this.name = name;
        this.program = program;
        this.dateRegistered = LocalDate.now();
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getProgram() {
        return program;
    }

    public LocalDate getDateRegistered() {
        return dateRegistered;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setProgram(String program) {
        this.program = program;
    }

    public Task get(int rowIndex) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
