package exemple;

import bandeau.Bandeau;

public abstract class Effect {
    protected final String m;
    public Effect(String m){this.m=m;}
    protected void init(Bandeau b){ if(m!=null) b.setMessage(m); }
    abstract public void playOn(Bandeau bandeau);
}