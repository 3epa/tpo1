package ru.itmo.se;

public class Dolphin extends Creature {
    public Dolphin() {
        super("Дельфин");
    }

    @Override
    public boolean believesIsSmarterThan(Creature other, Planet planet) {

        if (planet == null) {
            return false;
        }
        boolean comparisonByInventions = planet.allowsComparisonByInventions();

        long myRelaxations = this.countActivitiesOfType(ActivityType.RELAXATION);
        long theirInventions = other.countActivitiesOfType(ActivityType.INVENTION);

        return comparisonByInventions && myRelaxations > 0 && theirInventions > 0;
    }
}
