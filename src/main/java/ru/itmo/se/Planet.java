package ru.itmo.se;

import java.util.ArrayList;
import java.util.List;

public abstract class Planet implements ComparisonByInventions {
    private final String name;
    private final List<Creature> inhabitants;

    public Planet(String name) {
        this.name = name;
        this.inhabitants = new ArrayList<>();
    }

    public String getName() {
        return name;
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
