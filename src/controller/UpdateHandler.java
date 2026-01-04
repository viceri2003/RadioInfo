package controller;

import javax.swing.*;
import model.Program;
import model.Channel;



public class UpdateHandler extends SwingWorker<Void, Void> {
    private final Integer channelId;
    private final Observer observer;
    private final Parser parser = new Parser();
    private final RadioHttpClient client = new RadioHttpClient();



    public UpdateHandler(Observer observer) {

    }

    public UpdateHandler(int channelId, Observer observer) {


    }

    @Override
    protected Void doInBackground() throws Exception {
        return null;
    }
}
