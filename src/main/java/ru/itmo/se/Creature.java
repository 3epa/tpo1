package ru.itmo.se;

import java.util.ArrayList;
import java.util.List;

public abstract class Creature {
    private final List<Activity> activities;

    public Creature() {
        this.activities = new ArrayList<>();
    }

    public void performActivity(Activity activity) {
        if (activity != null) {
            activities.add(activity);
        }
    }

    public long countActivitiesOfType(ActivityType type) {
        return activities.stream()
                .filter(activity -> activity.getType().equals(type))
                .count();
    }

    public abstract boolean believesIsSmarterThan(Creature other, Planet planet);
}
