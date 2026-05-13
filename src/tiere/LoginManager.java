package tiere;

import java.io.*;
import java.util.Scanner;

public class LoginManager {
    private static final String DATEI = "users.txt";

    public static void registrieren(String user, String pass) {
        // Все ресурсы открываем в ОДНИХ круглых скобках через ;
        try (FileWriter fw = new FileWriter(DATEI, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {

            out.println(user + ":" + pass);

        } catch (IOException e) {
            System.err.println("Fehler beim Speichern: " + e.getMessage());
        }
    }

    public static boolean ueberpruefen(String user, String pass) {
        File file = new File(DATEI);
        if (!file.exists()) return false;

        try (Scanner sc = new Scanner(file)) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] parts = line.split(":");
                if (parts.length == 2 && parts[0].equals(user) && parts[1].equals(pass)) {
                    return true;
                }
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return false;
    }
}