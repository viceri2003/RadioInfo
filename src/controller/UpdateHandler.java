package controller;

import javax.swing.*;
import model.Program;
import model.Channel;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.*;
import java.util.stream.Collectors;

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
            return parser.parseChannels(client.fetchXml(url));
        } else {
            List<Program> allPrograms = new ArrayList<>();
            LocalDateTime now = LocalDateTime.now();

            for (int i = -1; i <= 1; i++) {
                String date = now.plusDays(i).toLocalDate().toString();
                String url = "https://api.sr.se/api/v2/scheduledepisodes?channelid=" + channelId +
                        "&date=" + date + "&pagination=false";
                try {
                    allPrograms.addAll(parser.parseSchedule(client.fetchXml(url)));
                } catch (Exception e) {
                }
            }

            return allPrograms.stream()
                    .filter(p -> p.getEndTime().isAfter(now.minusHours(12)) &&
                            p.getStartTime().isBefore(now.plusHours(12)))
                    .distinct()
                    .collect(Collectors.toList());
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
            observer.errorOccurred("Kunde inte ansluta till Sveriges Radio. Kontrollera din internetanslutning.");
        }
    }
}
