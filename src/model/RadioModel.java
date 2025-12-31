package model;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class RadioModel {
    private final Map<Integer, List<Program>> scheduleCache = new ConcurrentHashMap<>();
}
