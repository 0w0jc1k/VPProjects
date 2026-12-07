package Kontroler_2.Kontroler;

import Kontroler_2.Widok.IModelMultikina;
// import IUrzadzeniaKasy.IUrzadzeniaKasy;
// import Kontroler.Widok.IUrzadzeniaKasy;

public class KontrolerSprzedawcy implements IKontrolerSprzedawcy {
	protected IModelMultikina _model;
	protected IUrzadzeniaKasy.IUrzadzeniaKasy _urzadzenia;
	private NaliczenieZnizki _znizki;
	private IRejestratorStanuMiejsc _rejestrator;

	public KontrolerSprzedawcy(IModelMultikina aModel, Kontroler.Widok.IUrzadzeniaKasy aUrzadzenia) {
		throw new UnsupportedOperationException();
	}

	public void wyszukanieSeansu() {
		throw new UnsupportedOperationException();
	}

	public void rezerwowanieMiejsc() {
		throw new UnsupportedOperationException();
	}

	public void anulowanieRezerwacji() {
		throw new UnsupportedOperationException();
	}

	public void sprzedawanieBiletow() {
		throw new UnsupportedOperationException();
	}

	public void sprzedawanieBiletowZRezerwacji() {
		throw new UnsupportedOperationException();
	}

	public void zwrocenieBiletu() {
		throw new UnsupportedOperationException();
	}
}