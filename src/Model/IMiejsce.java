package Model;

/** Wspólny interfejs miejsca: zwykłego, opakowanego dekoratorem lub grupy miejsc (kompozyt). */
public interface IMiejsce {

    public boolean czyDostepne();

    public int[] dajNumery();

    public String opisz();
}
