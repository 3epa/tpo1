package ru.itmo.se;

import java.util.ArrayList;
import java.util.List;

public abstract class Planet implements ComparisonByInventions {
    private final List<Creature> inhabitants;

    public Planet() {
        this.inhabitants = new ArrayList<>();
    }

    public void addInhabitant(Creature creature) {
        if (creature != null && !inhabitants.contains(creature)) {
            inhabitants.add(creature);
        }
    }

    public List<Creature> getInhabitants() {
        return new ArrayList<>(inhabitants);
    }
}
