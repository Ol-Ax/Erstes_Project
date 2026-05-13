package main;

import tiere.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.text.*;
import java.awt.*;

public class PetGUI extends JFrame {
    private Haustier meinTier;
    private JTextPane display;
    private JLabel statusLabel;

    // 1. КОНСТРУКТОР - запускается при старте
    public PetGUI() {
        // Сначала вызываем окно логина
        loginFenster();

        // Если логин прошел успешно, идем дальше: выбор питомца
        String[] options = {"Katze", "Hund", "Papagei"};
        int choice = JOptionPane.showOptionDialog(null, "Wähle dein Tier:", "Haustier Simulator",
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);

        if (choice == -1) System.exit(0);

        String name = JOptionPane.showInputDialog("Wie soll dein Tier heißen?");
        if (name == null || name.isEmpty()) name = "Unbekannt";

        if (choice == 0) meinTier = new Katze(name);
        else if (choice == 1) meinTier = new Hund(name);
        else meinTier = new Papagei(name);

        // Настройка главного окна
        initMainUI();
    }

    // 2. МЕТОД ЛОГИНА - вынесен отдельно
    private void loginFenster() {
        String[] optionen = {"Login", "Registrieren"};
        int auswahl = JOptionPane.showOptionDialog(this,
                "Willkommen im Tierheim System",
                "Login",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null, optionen, optionen[0]);

        if (auswahl == -1) System.exit(0);

        String user = JOptionPane.showInputDialog(this, "Benutzername:");
        String pass = JOptionPane.showInputDialog(this, "Passwort:");

        if (user == null || pass == null || user.isEmpty()) {
            loginFenster();
            return;
        }

        if (auswahl == 0) { // LOGIN
            if (!LoginManager.ueberpruefen(user, pass)) {
                JOptionPane.showMessageDialog(this, "Falsche Daten!");
                loginFenster();
            }
        } else { // REGISTRIEREN
            LoginManager.registrieren(user, pass);
            JOptionPane.showMessageDialog(this, "Registriert! Bitte einloggen.");
            loginFenster();
        }
    }

    // 3. НАСТРОЙКА ИНТЕРФЕЙСА (чтобы не загромождать конструктор)
    private void initMainUI() {
        setTitle("Haustier Simulator - " + meinTier.getName());
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(30, 30, 30));

        // Статус (North)
        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(45, 45, 45));
        topPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        statusLabel = new JLabel();
        statusLabel.setForeground(Color.WHITE);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 22));
        topPanel.add(statusLabel);
        add(topPanel, BorderLayout.NORTH);

        // Лог событий (Center)
        display = new JTextPane();
        display.setEditable(false);
        display.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        display.setForeground(Color.WHITE);
        display.setBackground(new Color(40, 40, 40));
        display.setBorder(new EmptyBorder(20, 20, 20, 20));
        JScrollPane scrollPane = new JScrollPane(display);
        scrollPane.setBorder(null);
        add(scrollPane, BorderLayout.CENTER);

        // Кнопки (South)
        JPanel bottomPanel = new JPanel(new GridLayout(1, 6, 10, 0));
        bottomPanel.setBackground(new Color(45, 45, 45));
        bottomPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        addActionButton(bottomPanel, "Essen", 1);
        addActionButton(bottomPanel, "Schlafen", 2);
        addActionButton(bottomPanel, "Spielen", 3);
        addActionButton(bottomPanel, "Spezial", 5);

        JButton btnStatus = new JButton("Status");
        btnStatus.addActionListener(e -> appendToDisplay("Hunger: " + meinTier.getHunger() + "\n"));
        bottomPanel.add(btnStatus);

        JButton btnExit = new JButton("Beenden");
        btnExit.setBackground(new Color(180, 70, 70));
        btnExit.setForeground(Color.WHITE);
        btnExit.addActionListener(e -> System.exit(0));
        bottomPanel.add(btnExit);

        add(bottomPanel, BorderLayout.SOUTH);

        updateUI();
        setVisible(true);
        appendToDisplay("Eingeloggt. Willkommen!\n");
    }

    private void addActionButton(JPanel panel, String text, int type) {
        JButton btn = new JButton(text);
        btn.addActionListener(e -> performAction(type));
        panel.add(btn);
    }

    private void performAction(int type) {
        String info = switch (type) {
            case 1 -> meinTier.essen();
            case 2 -> meinTier.schlafen();
            case 3 -> meinTier.spielen();
            case 5 -> meinTier.spezialAktion();
            default -> "";
        };
        meinTier.vergehtZeit();
        appendToDisplay("[" + meinTier.getStunden() + ":00] " + info + "\n");
        updateUI();
        if (meinTier.getStunden() >= 24) {
            JOptionPane.showMessageDialog(this, meinTier.getTagesBericht());
            System.exit(0);
        }
    }

    private void appendToDisplay(String text) {
        try {
            Document doc = display.getDocument();
            doc.insertString(doc.getLength(), text, null);
            StyledDocument sdoc = display.getStyledDocument();
            SimpleAttributeSet center = new SimpleAttributeSet();
            StyleConstants.setAlignment(center, StyleConstants.ALIGN_CENTER);
            sdoc.setParagraphAttributes(0, sdoc.getLength(), center, false);
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void updateUI() {
        statusLabel.setText("Hunger: " + meinTier.getHunger() + " | Energie: " + meinTier.getEnergie() + " | Laune: " + meinTier.getLaune());
    }

    public static void main(String[] args) {

        // dunkle thema für popups
        UIManager.put("OptionPane.background", new Color(45, 45, 45));
        UIManager.put("Panel.background", new Color(45, 45, 45));
        UIManager.put("OptionPane.messageForeground", Color.WHITE);

        // button einstellungen für popups
        UIManager.put("Button.background", new Color(70, 130, 180));
        UIManager.put("Button.foreground", Color.WHITE);
        UIManager.put("Button.focusPainted", false);

        new PetGUI();
    }
}