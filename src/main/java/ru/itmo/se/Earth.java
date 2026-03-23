package ru.itmo.se;

public class Earth extends Planet {

    @Override
    public boolean allowsComparisonByInventions() {
        return true;
    }

    public Earth() {
        super("Земля");
    }
}
