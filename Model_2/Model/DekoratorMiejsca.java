package Model_2.Model;

public abstract class DekoratorMiejsca {
	protected IMiejsce _miejsce;

	public DekoratorMiejsca(IMiejsce aMiejsce) {
		throw new UnsupportedOperationException();
	}

	public abstract String opisz();

	public boolean czyDostepne() {
		throw new UnsupportedOperationException();
	}

	public int[] dajNumery() {
		throw new UnsupportedOperationException();
	}
}