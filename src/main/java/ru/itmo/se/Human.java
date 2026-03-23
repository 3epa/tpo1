package ru.itmo.se;

public class Human extends Creature {
    public Human() {
        super("Человек");
    }

    @Override
    public boolean believesIsSmarterThan(Creature other, Planet planet) {

        if (planet == null) {
            return false;
        }
        boolean comparisonByInventions = planet.allowsComparisonByInventions();

        long myInventions = this.countActivitiesOfType(ActivityType.INVENTION);
        long theirInventions = other.countActivitiesOfType(ActivityType.INVENTION);
        long theirRelaxations = other.countActivitiesOfType(ActivityType.RELAXATION);

        return comparisonByInventions && myInventions > theirInventions && theirRelaxations > 0;
    }
}
