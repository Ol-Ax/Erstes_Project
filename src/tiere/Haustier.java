package tiere;

public abstract class Haustier {
    protected String name;
    protected int hunger = 50;
    protected int energie = 50;
    protected int laune = 50;
    protected int stunden = 0; // Наш счетчик времени (Tages-System)

    public Haustier(String name) {
        this.name = name;
    }

    // getters für gui
    public String getName() { return name; }
    public int getHunger() { return hunger; }
    public int getEnergie() { return energie; }
    public int getLaune() { return laune; }
    public int getStunden() { return stunden; }

    // zeitlogik
    public void vergehtZeit() {
        this.stunden++;
    }

    // --- МЕТОДЫ ДЕЙСТВИЙ (теперь возвращают String!) ---
    public abstract String essen();
    public abstract String schlafen();
    public abstract String spielen();
    public abstract String spezialAktion();

    // Метод для вывода статуса (оставим как был, или можно тоже в String)
    public void statusAnzeigen() {
        System.out.println("\n--- STATUS von " + name + " ---");
        System.out.println("Hunger: " + hunger);
        System.out.println("Energie: " + energie);
        System.out.println("Laune: " + laune);
        System.out.println("Zeit: " + stunden + ":00 Uhr");
        System.out.println("----------------------");
    }

    // tagesbericht
    public String getTagesBericht() {
        return "\n=== TAGESBERICHT ===\n" +
                "Name: " + name + "\n" +
                "Endstatus Hunger: " + hunger + "\n" +
                "Endstatus Energie: " + energie + "\n" +
                "Endstatus Laune: " + laune + "\n" +
                "Stunden insgesamt: " + stunden + "\n" +
                "====================";
    }
}