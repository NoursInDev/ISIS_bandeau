package exemple;

/**
 * Classe utilitaire pour représenter la classe-association UML
 */
class ScenElement {

    Effect effect;
    int repeats;

    public ScenElement(Effect e, int r) {
        effect = e;
        repeats = r;
    }
}