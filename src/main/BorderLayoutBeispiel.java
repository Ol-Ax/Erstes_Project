//importieren alle swing elemente
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

//Klasse ist auch eine JFrame (extends)
public class BorderLayoutBeispiel extends JFrame{

    // Konstruktor der Klasse, wird auto. ausgeführt wenn: new BorderLayoutBeispiel(); aufgerufen wird
    public BorderLayoutBeispiel() {

        //fenstertitel ==========================================================
        setTitle("Modernes BorderLayout");
        setSize(700,450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(30,30,30));

        // north ==========================================================

        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(45,45,45));
        topPanel.setBorder(new EmptyBorder(15,15,15,15));
        JLabel titel = new JLabel("JEDES MAL BIN ICH HIER!");
        titel.setForeground(Color.WHITE);
        titel.setFont(new Font("Arial", Font.BOLD, 28));

        //position
        topPanel.add(titel);
        add(topPanel, BorderLayout.NORTH);  // add(was?,wo?)


        // center ==========================================================

        // Große TextArea
        JTextArea centerText = new JTextArea();

        // Text setzen
        centerText.setText("""
                Willkommen zum modernen BorderLayout Beispiel.

                Dieses Fenster benutzt:

                - BorderLayout
                - JPanel
                - JTextArea
                - JScrollPane
                - Farben

                Die Mitte enthält viel Text.
                Deshalb benutzen wir JScrollPane.

                Wenn der Text zu groß wird,
                erscheinen automatisch Scrollleisten.

                Dadurch kann man scrollen.

                Noch mehr Text...
                Noch mehr Text...
                Noch mehr Text...
                Noch mehr Text...
                Noch mehr Text...
                Noch mehr Text...
                Noch mehr Text...
                Noch mehr Text...
                """);

        centerText.setEditable(false);
        centerText.setFont(new Font("Segoe UI", Font.PLAIN, 17));
        centerText.setForeground(Color.WHITE);
        centerText.setBackground(new Color(40,40,40));
        centerText.setCaretColor(Color.WHITE);
        centerText.setBorder(new EmptyBorder(20,20,20,20));
        JScrollPane scrollPane = new JScrollPane(centerText);
        scrollPane.setBorder(null); // entfernt den rand
        scrollPane.getViewport().setBackground(new Color(40,40,40));
        add(scrollPane,BorderLayout.CENTER);

        // south ==========================================================

        // neues Panel erstellen
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(45,45,45));
        bottomPanel.setBorder(new EmptyBorder(10,10,10,10));

        JButton button = new JButton("Programm beenden.");

        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(new Color(70,130,180));
        button.setForeground(Color.WHITE);

        //beendet das programm bei klicken
        button.addActionListener(e -> System.exit(0));

        bottomPanel.add(button);

        add(bottomPanel,BorderLayout.SOUTH);

        setVisible(true);

    }

    public static void main(String[] args) {
        new BorderLayoutBeispiel(); //fenster starten
    }




}
