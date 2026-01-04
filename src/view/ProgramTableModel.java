package view;

import model.Program;

import javax.swing.table.AbstractTableModel;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class ProgramTableModel extends AbstractTableModel {

    private final String[] columnNames = {"Program", "Starttid", "Sluttid"};
    private List<Program> programs = new ArrayList<>();
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");

    public void setPrograms(List<Program> programs) {
        this.programs = programs;
        fireTableStructureChanged();
    }

    @Override
    public int getRowCount() {
        return programs.size();
    }
    @Override
    public int getColumnCount() {
        return columnNames.length;
    }
    @Override
    public String getColumnName(int col){
        return columnNames[col];
    }
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {}
}
