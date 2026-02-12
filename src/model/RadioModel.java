package model;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

public class RadioModel {
    private final Map<Integer, List<Program>> scheduleCache = new ConcurrentHashMap<>();
    private final Map<Integer, Long> lastUpdateTimestamp = new ConcurrentHashMap<>();
    private final List<Channel> channels = Collections.synchronizedList(new ArrayList<>());

    public void updateChannels(List<Channel> newChannels) {
        synchronized (channels) {
            channels.clear();
            channels.addAll(newChannels);
        }
    }

    public List<Channel> getChannels() {
        synchronized (channels) {
            return new ArrayList<>(channels);
        }
    }

    public synchronized void updateSchedule(int channelId, List<Program> programs) {
        scheduleCache.put(channelId, programs);
        lastUpdateTimestamp.put(channelId, System.currentTimeMillis());
    }

    public synchronized List<Program> getSchedule(int channelId) {
        return scheduleCache.getOrDefault(channelId, new ArrayList<>());
    }

    public boolean needsUpdate(int channelId) {
        Long lastUpdate = lastUpdateTimestamp.get(channelId);
        if(lastUpdate == null) {
            return true;
        }

        long oneHourInMills = 3600000;
        return (System.currentTimeMillis() - lastUpdate) > oneHourInMills;
    }

    public void forceUpdate(int channelId) {
        lastUpdateTimestamp.remove(channelId);
    }

}
