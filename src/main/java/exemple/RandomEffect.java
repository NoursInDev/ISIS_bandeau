package exemple;

import bandeau.Bandeau;

import java.awt.*;

public class RandomEffect extends Effect {
    private final RdSeqGen r = new RdSeqGen();
    private final int d;

    public RandomEffect(String msg, int delay) {
        super(msg);
        d = delay;
    }

    @Override
    public void playOn(Bandeau b) {
        super.init(b);
        Font f = b.getFont();
        String msg = b.getMessage();
        StringBuilder disp = new StringBuilder();
        for (int i = 0; i < msg.length(); i++) disp.append("_");
        b.setMessage(disp.toString());
        b.sleep(d);
        for (Integer i : r.randomIntegers(msg.length())) {
            disp.setCharAt(i, msg.charAt(i));
            b.setMessage(disp.toString());
            b.sleep(d);
        }
        b.setFont(f);
    }
}