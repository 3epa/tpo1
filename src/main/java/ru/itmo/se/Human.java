package ru.itmo.se;

public class Human extends Creature {
    public Human() {
    }

    @Override
    public boolean believesIsSmarterThan(Creature other, Planet planet) {
        if (!isComparisonContextValid(other, planet)) {
            return false;
        }

        long myInventions = this.countActivitiesOfType(ActivityType.INVENTION);
        long theirInventions = other.countActivitiesOfType(ActivityType.INVENTION);

        return myInventions > theirInventions;
    }
}
