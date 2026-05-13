package main;

import tiere.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ВЫБОР ЖИВОТНОГО В СТОЛБИК
        System.out.println("Wähle ein Tier:");
        System.out.println("1. Katze");
        System.out.println("2. Hund");
        System.out.println("3. Papagei");
        System.out.print("Deine Wahl: ");

        int wahl = sc.nextInt();
        sc.nextLine(); // Чистим буфер

        System.out.println("\nWie soll dein Tier heißen?");
        String name = sc.nextLine();

        Haustier meinTier;
        if (wahl == 1) meinTier = new Katze(name);
        else if (wahl == 2) meinTier = new Hund(name);
        else meinTier = new Papagei(name);

        int menuWahl;
        do {
            System.out.println("\n--- MENÜ (Zeit: " + meinTier.getStunden() + ":00 Uhr) ---");
            System.out.println("1. Essen");
            System.out.println("2. Schlafen");
            System.out.println("3. Spielen");
            System.out.println("4. Status anzeigen");
            System.out.println("5. Spezialaktion");
            System.out.println("0. Beenden");
            System.out.print("Deine Wahl: ");

            menuWahl = sc.nextInt();

            // ПУСТАЯ СТРОКА ПЕРЕД ВЫВОДОМ
            System.out.println();

            String eventText = "";

            // ЛИНИЯ СВЕРХУ
            if (menuWahl != 0) {
                System.out.println("--------------------------------------------------");
            }

            switch (menuWahl) {
                case 1:
                    eventText = meinTier.essen();
                    System.out.println(eventText);
                    break;
                case 2:
                    eventText = meinTier.schlafen();
                    System.out.println(eventText);
                    break;
                case 3:
                    eventText = meinTier.spielen();
                    System.out.println(eventText);
                    break;
                case 4:
                    meinTier.statusAnzeigen();
                    break;
                case 5:
                    eventText = meinTier.spezialAktion();
                    System.out.println(eventText);
                    break;
                case 0:
                    System.out.println("Auf Wiedersehen!");
                    break;
                default:
                    System.out.println("Ungültige Wahl!");
            }

            // ЛОГИКА ВРЕМЕНИ
            if (menuWahl != 0 && menuWahl != 4) {
                meinTier.vergehtZeit();
                System.out.println("Eine Stunde ist vergangen. Aktuelle Zeit: " + meinTier.getStunden() + ":00 Uhr.");
            }

            // ЛИНИЯ СНИЗУ
            if (menuWahl != 0) {
                System.out.println("--------------------------------------------------");
            }

            // ПРОВЕРКА КОНЦА ДНЯ
            if (meinTier.getStunden() >= 24) {
                System.out.println(meinTier.getTagesBericht());
                System.out.println("\nDer Tag ist vorbei. Dein Haustier geht schlafen.");
                break;
            }

        } while (menuWahl != 0);

        sc.close();
    }
}