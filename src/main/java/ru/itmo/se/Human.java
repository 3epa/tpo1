package ru.itmo.se;

public class Human extends Creature {
    public Human() {
    }

    @Override
    public boolean believesIsSmarterThan(Creature other, Planet planet) {

        if (planet == null) {
            return false;
        }
        if (!planet.getInhabitants().contains(this) || !planet.getInhabitants().contains(other)) {
            return false;
        }
        boolean comparisonByInventions = planet.allowsComparisonByInventions();

        long myInventions = this.countActivitiesOfType(ActivityType.INVENTION);
        long theirInventions = other.countActivitiesOfType(ActivityType.INVENTION);
        long theirRelaxations = other.countActivitiesOfType(ActivityType.RELAXATION);

        return comparisonByInventions && myInventions > theirInventions && theirRelaxations > 0;
    }
}
