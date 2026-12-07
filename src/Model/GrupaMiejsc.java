package Model;

/** Wzorzec Kompozyt: grupa miejsc (np. kilka miejsc w jednej rezerwacji); operacje przekazuje wszystkim miejscom. */
public class GrupaMiejsc implements IMiejsce {
    private java.util.Vector<IMiejsce> _miejsca = new java.util.Vector<IMiejsce>();

    public void dodajMiejsce(IMiejsce aMiejsce) {
        throw new UnsupportedOperationException();
    }

    public boolean czyDostepne() {
        throw new UnsupportedOperationException();
    }

    public int[] dajNumery() {
        throw new UnsupportedOperationException();
    }

    public String opisz() {
        throw new UnsupportedOperationException();
    }
}
