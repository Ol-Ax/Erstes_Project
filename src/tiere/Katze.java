package tiere;

import utils.EventManager;

public class Katze extends Haustier {

    public Katze(String name) {
        super(name);
    }

    @Override
    public String essen() {
        int event = EventManager.throwDice();
        String result;

        if (event == 1) {
            result = name + " frisst brav sein Futter. Miau!";
            hunger -= 20;
        } else if (event == 2) {
            result = name + " spielt mit dem Essen und macht Dreck.";
            hunger -= 5;
            laune += 5;
        } else if (event == 3) {
            result = name + " findet das Futter eklig.";
            laune -= 10;
        } else {
            result = name + " klaut einen Snack vom Tisch!";
            hunger -= 25;
            laune += 10;
        }

        if (hunger < 0) hunger = 0;
        return result;
    }

    @Override
    public String schlafen() {
        energie += 30;
        hunger += 10;
        if (energie > 100) energie = 100;
        return name + " schläft tief und fest und schnurrt.";
    }

    @Override
    public String spielen() {
        int event = EventManager.throwDice();
        String result;

        if (event == 1 || event == 2) {
            result = name + " jagt einen Laserpointer. Sehr aktiv!";
            laune += 20;
            energie -= 15;
        } else {
            result = name + " hat keine Lust zu spielen.";
            laune -= 5;
        }

        if (laune > 100) laune = 100;
        if (energie < 0) energie = 0;
        return result;
    }

    @Override
    public String spezialAktion() {
        return kratzen();
    }

    public String kratzen() {
        laune += 10;
        if (laune > 100) laune = 100;
        return name + " wetzt die Krallen am Sofa. Autsch!";
    }
}