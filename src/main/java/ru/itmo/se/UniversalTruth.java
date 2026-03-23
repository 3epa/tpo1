package ru.itmo.se;

public class UniversalTruth {
    public boolean isActuallySmarter(Creature c1, Creature c2) {
        return c1 instanceof Dolphin && c2 instanceof Human;
    }
}
