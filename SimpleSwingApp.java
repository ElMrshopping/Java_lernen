import javax.swing.*;
import java.awt.event.*;

public class SimpleSwingApp {
    public static void main(String[] args) {
        // Erstelle ein Fenster (Frame)
        JFrame frame = new JFrame("Mein erstes GUI");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Erstelle einen Button
        JButton button = new JButton("Klick mich!");

        // Event-Handler für Klick
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(frame, "Button wurde geklickt!");
            }
        });

        // Button ins Fenster hinzufügen
        frame.add(button);

        // Fenster sichtbar machen
        frame.setVisible(true);
    }
}
