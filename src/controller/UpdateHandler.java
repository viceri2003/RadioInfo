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
        this.observer = observer;
        this.channelId = null;
    }

    public UpdateHandler(int channelId, Observer observer) {
        this.channelId = channelId;
        this.observer = observer;
    }

    @Override
    protected Void doInBackground() throws Exception {
        if(channelId == null){

        }
    }
}
