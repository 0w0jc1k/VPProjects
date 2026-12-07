package Model_2.Model;

public class Obs³ugaMiejsc {
	private IDAOMiejsc _dao;
	private IObserwatorMiejsc[] _obserwatorzy;

	public Obs³ugaMiejsc(IDAOMiejsc aDao) {
		throw new UnsupportedOperationException();
	}

	public boolean czyMiejscaDostepne(String aIdSeansu, int[] aMiejsca) {
		throw new UnsupportedOperationException();
	}

	public boolean zmienStanMiejsc(String aIdSeansu, int[] aMiejsca, String aNowyStan, int aStanowisko) {
		throw new UnsupportedOperationException();
	}

	public void dodajObserwatora(IObserwatorMiejsc aO) {
		throw new UnsupportedOperationException();
	}

	public void usunObserwatora(IObserwatorMiejsc aO) {
		throw new UnsupportedOperationException();
	}

	private void powiadomObserwatorow(String aIdSeansu, int aMiejsce, String aStaryStan, String aNowyStan, int aStanowisko) {
		throw new UnsupportedOperationException();
	}

	public String pobierzStanSali(Object aIdSeansu) {
		throw new UnsupportedOperationException();
	}
}