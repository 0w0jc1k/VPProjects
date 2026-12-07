package Kontroler_2.Kontroler;

import Kontroler_2.Widok.IModelMultikina;

public abstract class Polecenie {
	protected IModelMultikina _model;

	public Polecenie(IModelMultikina aModel) {
		throw new UnsupportedOperationException();
	}

	public abstract void wykonaj();
}