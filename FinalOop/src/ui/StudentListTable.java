package ui;

import model.Task;
import javax.swing.table.AbstractTableModel;
import java.util.List;
import java.util.ArrayList;

public class StudentListTable extends AbstractTableModel {

    private List<Task> tasks;
    private String[] columnNames = {"Name", "Student ID", "Program", "Date Registered"};

    public StudentListTable(List<Task> allStudent) {
        this.tasks = allStudent != null ? allStudent : new ArrayList<>();
    }

    public void setStudents(List<Task> students) {
        this.tasks = students != null ? students : new ArrayList<>();
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return tasks == null ? 0 : tasks.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public String getColumnName(int columnIndex) {
        return columnNames[columnIndex];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndexx) {
        Task task = tasks.get(rowIndex);
        switch (columnIndexx) {
            case 0:
                return task.getStudentId();
            case 1:
                return task.getName();
            case 2:
                return task.getProgram();
            case 3:
                return task.getDateRegistered();
            default:
                return null;
        }
    }

}
