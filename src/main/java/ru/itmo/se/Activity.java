package ru.itmo.se;

public class Activity {
    private final String name;
    private final ActivityType type;

    public Activity(String name, ActivityType type) {
        this.name = name;
        this.type = type;
    }

    public ActivityType getType() {
        return type;
    }
}
