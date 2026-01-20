package controller;

import javax.swing.*;
import model.Program;
import model.Channel;

import java.time.LocalDate;
import java.util.List;

public class UpdateHandler extends SwingWorker<Object, Void> {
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
    protected Object doInBackground() throws Exception {
        if (channelId == null) {
            String url = "https://api.sr.se/api/v2/channels?pagination=false";

            System.out.println("DEBUG: Försöker hämta kanaler: " + url);

            String xml = client.fetchXml(url);
            return parser.parseChannels(xml);
        } else {
            String date = LocalDate.now().toString();

            String url = "https://api.sr.se/api/v2/scheduledepisodes?channelid=" + channelId +
                    "&date=" + date + "&pagination=false";

            System.out.println("DEBUG: Försöker hämta tablå: " + url);

            String xml = client.fetchXml(url);
            return parser.parseSchedule(xml);
        }
    }

    @Override
    protected void done() {
        try{
            Object result = get();

            if(channelId == null){
                observer.channelsAvailable((List<Channel>) result);
            }else{
                observer.scheduleAvailable(channelId, (List<Program>) result);
            }
        }catch(Exception e){
            /*e.printStackTrace();*/
            observer.errorOccurred("Kunde inte hämta data: " + e.getMessage());
        }
    }
}
