package tiere;

import utils.EventManager;

public class Papagei extends Haustier {

    public Papagei(String name) {
        super(name);
    }

    @Override
    public String essen() {
        int event = EventManager.throwDice();
        String result;

        if (event == 1) {
            result = name + " pickt vorsichtig seine Kerne. Knusper!";
            hunger -= 15;
        } else if (event == 2) {
            result = name + " wirft die Hälfte des Futters aus dem Käfig...";
            hunger -= 5;
            laune -= 5;
        } else {
            result = name + " genießt ein Stück Apfel. Lecker!";
            hunger -= 10;
            laune += 10;
        }

        if (hunger < 0) hunger = 0;
        return result;
    }

    @Override
    public String schlafen() {
        energie += 25;
        hunger += 5;
        if (energie > 100) energie = 100;
        return name + " steckt den Kopf unter den Flügel und schläft.";
    }

    @Override
    public String spielen() {
        int event = EventManager.throwDice();
        String result;

        if (event <= 2) {
            result = name + " schaukelt wild hin und her. Viel Spaß!";
            laune += 20;
            energie -= 10;
        } else {
            result = name + " knabbert lieber an seinen Gitterstäben.";
            laune += 5;
        }

        if (laune > 100) laune = 100;
        if (energie < 0) energie = 0;
        return result;
    }

    @Override
    public String spezialAktion() {
        return sprechen();
    }

    public String sprechen() {
        laune += 15;
        if (laune > 100) laune = 100;
        return name + " krächzt laut: 'Hallo! Gib mir einen Keks!'";
    }
}