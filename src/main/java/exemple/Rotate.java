package exemple;
import bandeau.Bandeau;

public class Rotate extends Effect {
    private final int d;
    private final int n;
    private final boolean cw;
    public Rotate(String msg,int p,int duree,boolean sens){super(msg);d=duree;n=p;cw=sens;}
    @Override
    public void playOn(Bandeau b){
        super.init(b);
        int delay=d/n;
        double old=b.getRotation();
        int inc=cw?1:-1;
        for(int pas=0;Math.abs(pas)!=n;pas+=inc){
            double theta=(Math.PI*2*pas)/n;
            b.setRotation(theta);
            b.sleep(delay);
        }
        b.setRotation(old);
    }
}