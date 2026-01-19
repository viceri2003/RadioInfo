package view;

import controller.Observer;
import model.Program;
import model.RadioModel;

import javax.swing.*;
import java.util.List;

public class RadioInfo extends JFrame implements Observer {

    private final RadioModel model = new RadioModel();
    private final ProgramTableModel tableModel = new ProgramTableModel();
    private JTable table;
    private JTextArea descriptionArea;
    private JMenu channelMenu;
    private JLabel statusLavel;
    private int currentChannelId = -1;
    private Timer autoUpdateTimer;

    public RadioInfo() {
        super("Sveriges Radio");
    }




    public void initGUI(){

    }


    @Override
    public void channelsAvailable(){

    }

    @Override
    public void scheduleAvailable(int channelId, List<Program> programs) {
    }

    @Override
    public void errorOccured(String errorMessage){

    }
}
