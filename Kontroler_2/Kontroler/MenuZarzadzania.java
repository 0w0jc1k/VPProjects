package Kontroler_2.Kontroler;

import Kontroler_2.Widok.IModelMultikina;

public abstract class MenuZarzadzania {
	protected IModelMultikina _model;
	private Polecenie _odswiezenie;
	private java.util.Vector<Polecenie> _polecenie;

	public MenuZarzadzania(Polecenie aOdswiezenie) {
		throw new UnsupportedOperationException();
	}

	public void dodajPolecenie(String aNazwa, Polecenie aPolecenie) {
		throw new UnsupportedOperationException();
	}

	public void obsluz() {
		throw new UnsupportedOperationException();
	}
}