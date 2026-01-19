package controller;

import model.Channel;
import model.Program;
import java.util.List;

public interface Observer {
    void channelsAvailable(List<Channel> channels);
    void scheduleAvailable(int channelId, List<Program> programs);
    void errorOccurred(String errorMessage);

    void channelsAvailable()

    void errorOccured(String errorMessage)
}
