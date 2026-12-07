package Model_2.Model;

public class ModelMultikina implements IModelMultikina {
	private Obs³ugaMiejsc _miejsca;
	private Obs³ugaBiletów _bilety;
	private Obs³ugaKlientów _klienci;
	private Obs³ugaRezerwacji _rezerwacje;
	private Obs³ugaSeansów _seanse;

	public ModelMultikina() {
		throw new UnsupportedOperationException();
	}

	public String[] znajdzSeanse(String aTytul) {
		throw new UnsupportedOperationException();
	}

	public String pobierzStanSali(String aIdSeansu) {
		throw new UnsupportedOperationException();
	}

	public String[] pobirzRepertuar() {
		throw new UnsupportedOperationException();
	}

	public boolean czySalaWolna(int aNrSali, String aTermin) {
		throw new UnsupportedOperationException();
	}

	public String dodajSeans(String[] aDane) {
		throw new UnsupportedOperationException();
	}

	public boolean zmienSeans(String aIdSeansu, String[] aDane) {
		throw new UnsupportedOperationException();
	}

	public boolean usunSeans(String aIdSeansu) {
		throw new UnsupportedOperationException();
	}

	public String[] znajdzKlientow(String aKlient) {
		throw new UnsupportedOperationException();
	}

	public String[] pobierzKlientow() {
		throw new UnsupportedOperationException();
	}

	public String dodajKlienta(String[] aDane) {
		throw new UnsupportedOperationException();
	}

	public boolean zmienKlienta(String aIdKlienta, String[] aDane) {
		throw new UnsupportedOperationException();
	}

	public boolean usunKlienta(String aIdKlienta) {
		throw new UnsupportedOperationException();
	}

	public String dodajRezerwacje(String aIdSeansu, int[] aMiejsca, String aDaneKlienta) {
		throw new UnsupportedOperationException();
	}

	public String znajdzRezerwacje(String aRezer) {
		throw new UnsupportedOperationException();
	}

	public boolean usunRezerwacje(String aIdRezerwacji) {
		throw new UnsupportedOperationException();
	}

	public double pobierzCene(String aIdSeansu) {
		throw new UnsupportedOperationException();
	}

	public String zapiszPlatnosc(double aCena) {
		throw new UnsupportedOperationException();
	}

	public String zapiszBilet(String aIdSeansu, int aMiejsce, double aCena, String aRodzajZnizki, String aIdRezerwacji) {
		throw new UnsupportedOperationException();
	}

	public String pobierzBilet(String aNumer) {
		throw new UnsupportedOperationException();
	}

	public boolean czyMoznaZwrocic(String aNumer) {
		throw new UnsupportedOperationException();
	}

	public boolean oznaczZwrot(String aNumer) {
		throw new UnsupportedOperationException();
	}

	public void odnotujWydruk(String aNumer) {
		throw new UnsupportedOperationException();
	}

	public boolean czyMiejscaDostepne(String aIdSeansu, int[] aMiejsca) {
		throw new UnsupportedOperationException();
	}

	public boolean zmienStanMiejsc(String aIdSeansu, int[] aMiejsca, String aNowyStan, int aStanowisko) {
		throw new UnsupportedOperationException();
	}

	public double pobierzWysokoscZnizki(String aRodzajZnizki) {
		throw new UnsupportedOperationException();
	}

	public String pobierzStanSali(Object aIdSeansu) {
		throw new UnsupportedOperationException();
	}

	public String[] pobierzRepertuar() {
		throw new UnsupportedOperationException();
	}
}