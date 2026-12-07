package Kontroler_2.Kontroler;

public abstract class Znizka {
	private Znizka _nastepne;

	public Znizka ustawNastepne(Znizka aOgniwo) {
		throw new UnsupportedOperationException();
	}

	public double obliczCene(String aRodzaj, double aCena) {
		throw new UnsupportedOperationException();
	}

	protected abstract boolean czyObsluguje(String aRodzaj);

	protected abstract double cenaPoZnizce(double aCena);
}