package view;

import controller.Observer;
import model.Program;

import javax.swing.*;
import java.util.List;

public class RadioInfo extends JFrame implements Observer {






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
