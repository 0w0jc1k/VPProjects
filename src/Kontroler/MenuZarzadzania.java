package Kontroler;

import Model.IModelMultikina;

public abstract class MenuZarzadzania {
    protected IModelMultikina _model;
    private Polecenie _odswiezenie;
    private java.util.Vector<Polecenie> _polecenie;

    public MenuZarzadzania(Polecenie aOdswiezenie) {
        this._odswiezenie = aOdswiezenie;
        this._polecenie = new java.util.Vector<Polecenie>();
    }

    public void dodajPolecenie(String aNazwa, Polecenie aPolecenie) {
        throw new UnsupportedOperationException();
    }

    public void obsluz() {
        throw new UnsupportedOperationException();
    }
}
