package ru.itmo.se;

import java.util.ArrayList;
import java.util.List;

public abstract class Creature {
    private final String name;
    private final List<Activity> activities;

    public Creature(String name) {
        this.name = name;
        this.activities = new ArrayList<>();
    }

    public void performActivity(Activity activity) {
        activities.add(activity);
    }

    public long countActivitiesOfType(ActivityType type) {
        return activities.stream()
                .filter(activity -> activity.getType().equals(type))
                .count();
    }

    public String getName() {
        return name;
    }

    public abstract boolean believesIsSmarterThan(Creature other, Planet planet);
}
