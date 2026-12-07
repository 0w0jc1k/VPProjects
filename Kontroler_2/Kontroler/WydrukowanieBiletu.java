package Kontroler_2.Kontroler;

import Kontroler_2.Widok.IModelMultikina;
import IUrzadzeniaKasy.IDrukarka;

public class WydrukowanieBiletu extends Operacja {
	private IModelMultikina _model;
	private IDrukarka _drukarka;
	private String _bilet;

	public WydrukowanieBiletu(IModelMultikina aModel, IDrukarka aDrukarka, String aBilet) {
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