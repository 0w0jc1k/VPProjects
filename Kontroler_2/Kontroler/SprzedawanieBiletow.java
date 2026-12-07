package Kontroler_2.Kontroler;

// import IUrzadzeniaKasy.IUrzadzeniaKasy;
// import Kontroler.Widok.IUrzadzeniaKasy;
import Kontroler.Kontroler.NaliczenieZnizki;

public class SprzedawanieBiletow extends OperacjaNaMiejscach {
	private IUrzadzeniaKasy.IUrzadzeniaKasy _urzadzenia;
	private NaliczenieZnizki _znizki;
	protected double _cenaPodstawowa;
	protected double _cenaDoZaplaty;

	public SprzedawanieBiletow(IModelMultikina aModel, IRejestratorStanuMiejsc aRejestrator, Kontroler.Widok.IUrzadzeniaKasy aUrzadzenia, NaliczenieZnizki aZnizki) {
		throw new UnsupportedOperationException();
	}

	protected void pobierzDane() {
		throw new UnsupportedOperationException();
	}

	protected boolean sprawdzWarunek() {
		throw new UnsupportedOperationException();
	}

	protected boolean zatwierdz() {
		throw new UnsupportedOperationException();
	}

	protected void zapiszOperacje() {
		throw new UnsupportedOperationException();
	}

	protected String nowyStan() {
		throw new UnsupportedOperationException();
	}

	protected void poRejestracji() {
		throw new UnsupportedOperationException();
	}

	protected String komunikatOdmowy() {
		throw new UnsupportedOperationException();
	}

	protected String komunikatSukcesu() {
		throw new UnsupportedOperationException();
	}

	private String generujBilet() {
		throw new UnsupportedOperationException();
	}
}