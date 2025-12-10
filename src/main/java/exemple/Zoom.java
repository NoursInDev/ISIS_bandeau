package exemple;

import bandeau.Bandeau;

public class Zoom extends Effect {
    private final int d;

    public Zoom(String msg, int delay) {
        super(msg);
        d = delay;
    }

    @Override
    public void playOn(Bandeau b) {
        init(b);
        for (int s = 1; s < 40; s++) {
            b.setFont(new java.awt.Font("Monospaced", java.awt.Font.BOLD, s));
            b.sleep(d);
        }
    }
}