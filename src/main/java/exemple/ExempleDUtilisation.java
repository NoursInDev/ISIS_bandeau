package exemple;

import bandeau.Bandeau;

import java.awt.*;

public class ExempleDUtilisation {

    private final Bandeau monBandeau = new Bandeau();

    public static void main(String[] args) {
        new ExempleDUtilisation().exemple();
    }

    public void exemple() {
        Font originalFont = monBandeau.getFont();
        Color originalBack = monBandeau.getBackground();
        Color originalFore = monBandeau.getForeground();

        monBandeau.setMessage("Welcome to the demo");
        monBandeau.sleep(800);

        monBandeau.setMessage("Switching to Serif Italic 18");
        monBandeau.setFont(new Font("Serif", Font.ITALIC, 18));
        monBandeau.sleep(1200);

        monBandeau.setMessage("Smooth zoom in");
        for (int size = 12; size <= 60; size += 6) {
            monBandeau.setFont(new Font("Dialog", Font.BOLD, size));
            monBandeau.sleep(80);
        }
        monBandeau.sleep(600);

        monBandeau.setMessage("Rotate counter-clockwise");
        for (int i = 0; i <= 100; i++) {
            monBandeau.setRotation(-2 * Math.PI * i / 100.0);
            monBandeau.sleep(50);
        }
        monBandeau.sleep(400);

        monBandeau.setMessage("Background -> Light Gray");
        monBandeau.setBackground(Color.LIGHT_GRAY);
        monBandeau.sleep(700);

        monBandeau.setMessage("Foreground -> Blue");
        monBandeau.setForeground(new Color(10, 90, 200));
        monBandeau.sleep(900);

        monBandeau.setMessage("Quick messages...");
        String[] quick = {"Ready", "Set", "Go!", "Done"};
        for (String m : quick) {
            monBandeau.setMessage(m);
            monBandeau.sleep(350);
        }

        monBandeau.setMessage("Finalizing...");
        monBandeau.sleep(700);

        monBandeau.setFont(originalFont);
        monBandeau.setForeground(originalFore);
        monBandeau.setBackground(originalBack);
        monBandeau.setMessage("All operations complete");
        monBandeau.sleep(1000);
        monBandeau.close();
    }
}