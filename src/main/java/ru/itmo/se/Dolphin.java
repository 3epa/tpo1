package ru.itmo.se;

public class Dolphin extends Creature {
    public Dolphin() {
    }

    @Override
    public boolean believesIsSmarterThan(Creature other, Planet planet) {

        if (!isComparisonContextValid(other, planet)) {
            return false;
        }

        long myRelaxations = this.countActivitiesOfType(ActivityType.RELAXATION);
        long theirInventions = other.countActivitiesOfType(ActivityType.INVENTION);

        return myRelaxations > 0 && theirInventions > 0;
    }
}
