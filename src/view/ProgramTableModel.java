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

    }
}
