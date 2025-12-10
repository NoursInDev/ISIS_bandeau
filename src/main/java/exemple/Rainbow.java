package exemple;
import bandeau.Bandeau;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
public class Rainbow extends Effect{

    private final List<Color> myColors;
    public Rainbow(String msg,int steps){
        super(msg);myColors=new ArrayList<>();
        for(int i=0;i<steps;i++){float h=((float)i)/((float)steps);
            myColors.add(new Color(Color.HSBtoRGB(h,1.0f,1.0f)));}}

    @Override public void playOn(Bandeau b){
        super.init(b);for(Color c:myColors){b.setForeground(c);b.sleep(300);}
    }
}