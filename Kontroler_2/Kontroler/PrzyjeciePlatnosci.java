package Kontroler_2.Kontroler;

import Kontroler_2.Widok.IModelMultikina;
import IUrzadzeniaKasy.ITerminal;

public class PrzyjeciePlatnosci extends Operacja {
	private IModelMultikina _model;
	private ITerminal _terminal;
	private double _cena;

	public PrzyjeciePlatnosci(IModelMultikina aModel, ITerminal aTerminal, double aCena) {
		throw new UnsupportedOperationException();
	}

	protected boolean wyslijDoUrzadzenia() {
		throw new UnsupportedOperationException();
	}

	protected void odnotujSukces() {
		throw new UnsupportedOperationException();
	}

	protected String komunikatBledu() {
		throw new UnsupportedOperationException();
	}
}