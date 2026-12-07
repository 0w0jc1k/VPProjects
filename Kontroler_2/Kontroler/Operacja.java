package Kontroler_2.Kontroler;

public abstract class Operacja {

	public Operacja() {
		throw new UnsupportedOperationException();
	}

	public boolean wykonaj() {
		throw new UnsupportedOperationException();
	}

	protected abstract boolean wyslijDoUrzadzenia();

	protected abstract void odnotujSukces();

	protected abstract String komunikatBledu();

	private boolean czyPonownie() {
		throw new UnsupportedOperationException();
	}
}