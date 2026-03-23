package ru.itmo.se;

public class Dolphin extends Creature {
    public Dolphin() {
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

        long myRelaxations = this.countActivitiesOfType(ActivityType.RELAXATION);
        long theirInventions = other.countActivitiesOfType(ActivityType.INVENTION);

        return comparisonByInventions && myRelaxations > 0 && theirInventions > 0;
    }
}
