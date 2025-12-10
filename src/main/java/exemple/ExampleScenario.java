package exemple;

import bandeau.Bandeau;

public class ExampleScenario {

    public static void main(String[] args) {
        String message;
        if (args.length > 0) {message = args[0];} else {message = "Demo";}
        ExampleScenario instance = new ExampleScenario();
        instance.exemple(message);
    }

    public void exemple(String message) {
        Scenario s = new Scenario();
        s.addEffect(new TeleType("test", 100), 1);
        s.addEffect(new RandomEffect("pendu", 400), 1);
        Bandeau b = new Bandeau();
        b.setMessage(message);
        b.sleep(2000);
        s.playOn(b);
        b.close();
    }

}