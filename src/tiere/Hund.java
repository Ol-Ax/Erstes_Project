package tiere;

import utils.EventManager;

public class Hund extends Haustier {

    public Hund(String name) {
        super(name);
    }

    @Override
    public String essen() {
        int event = EventManager.throwDice();
        String result;

        if (event == 1) {
            result = name + " frisst gierig seinen Napf leer. Wuff!";
            hunger -= 25;
        } else if (event == 2) {
            result = name + " kaut lieber auf einem Knochen herum.";
            hunger -= 10;
            laune += 10;
        } else {
            result = name + " bettelt am Tisch, bekommt aber nichts.";
            laune -= 5;
        }

        if (hunger < 0) hunger = 0;
        return result;
    }

    @Override
    public String schlafen() {
        energie += 40;
        hunger += 15;
        if (energie > 100) energie = 100;
        return name + " schläft laut schnarchend in seinem Körbchen.";
    }

    @Override
    public String spielen() {
        int event = EventManager.throwDice();
        String result;

        if (event <= 3) {
            result = name + " bringt freudig den Stock zurück!";
            laune += 25;
            energie -= 20;
        } else {
            result = name + " ist zu müde zum Rennen.";
            laune -= 5;
        }

        if (laune > 100) laune = 100;
        if (energie < 0) energie = 0;
        return result;
    }

    @Override
    public String spezialAktion() {
        return bellen();
    }

    public String bellen() {
        laune += 5;
        return name + " bellt laut den Postboten an!";
    }
}