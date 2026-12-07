package Model;

/**
 * Wzorzec Fasada: graniczna klasa komponentu Model. Tworzy i łączy klasy wewnętrzne (DAO, Obsługa...,
 * obserwatorów) oraz przekazuje żądania Kontrolera do odpowiednich klas Obsługa...
 */
public class ModelMultikina implements IModelMultikina {
    private ObsługaMiejsc _miejsca;
    private ObsługaBiletów _bilety;
    private ObsługaKlientów _klienci;
    private ObsługaRezerwacji _rezerwacje;
    private ObsługaSeansów _seanse;

    public ModelMultikina() {
        // Jedno DAO (adapter warstwy zasobów) współdzielone przez wszystkie klasy Obsługa...
        DAO dao = new DAO();
        this._seanse = new ObsługaSeansów(dao);
        this._miejsca = new ObsługaMiejsc(dao);
        this._bilety = new ObsługaBiletów(dao);
        this._rezerwacje = new ObsługaRezerwacji(dao);
        this._klienci = new ObsługaKlientów(dao);
        // Obserwatorzy zmian stanu miejsc (PU11).
        this._miejsca.dodajObserwatora(new DziennikZdarzeń(dao));
        this._miejsca.dodajObserwatora(new PublikatorStanuMiejsc());
    }

    public String[] znajdzSeanse(String aTytul) {
        return this._seanse.znajdzSeanse(aTytul);
    }

    public String pobierzStanSali(String aIdSeansu) {
        return this._miejsca.pobierzStanSali(aIdSeansu);
    }

    public String[] pobierzRepertuar() {
        return this._seanse.pobierzRepertuar();
    }

    public boolean czySalaWolna(int aNrSali, String aTermin) {
        return this._seanse.czySalaWolna(aNrSali, aTermin);
    }

    public String dodajSeans(String[] aDane) {
        return this._seanse.dodajSeans(aDane);
    }

    public boolean zmienSeans(String aIdSeansu, String[] aDane) {
        return this._seanse.zmienSeans(aIdSeansu, aDane);
    }

    public boolean usunSeans(String aIdSeansu) {
        return this._seanse.usunSeans(aIdSeansu);
    }

    public String[] znajdzKlientow(String aKlient) {
        return this._klienci.znajdzKlientow(aKlient);
    }

    public String[] pobierzKlientow() {
        return this._klienci.pobierzKlientow();
    }

    public String dodajKlienta(String[] aDane) {
        return this._klienci.dodajKlienta(aDane);
    }

    public boolean zmienKlienta(String aIdKlienta, String[] aDane) {
        return this._klienci.zmienKlienta(aIdKlienta, aDane);
    }

    public boolean usunKlienta(String aIdKlienta) {
        return this._klienci.usunKlienta(aIdKlienta);
    }

    public String dodajRezerwacje(String aIdSeansu, int[] aMiejsca, String aDaneKlienta) {
        return this._rezerwacje.dodajRezerwacje(aIdSeansu, aMiejsca, aDaneKlienta);
    }

    public String znajdzRezerwacje(String aRezer) {
        return this._rezerwacje.znajdzRezerwacje(aRezer);
    }

    public boolean usunRezerwacje(String aIdRezerwacji) {
        return this._rezerwacje.usunRezerwacje(aIdRezerwacji);
    }

    public double pobierzCene(String aIdSeansu) {
        return this._bilety.pobierzCene(aIdSeansu);
    }

    public String zapiszPlatnosc(double aCena) {
        return this._bilety.zapiszPlatnosc(aCena);
    }

    public String zapiszBilet(String aIdSeansu, int aMiejsce, double aCena, String aRodzajZnizki, String aIdRezerwacji) {
        return this._bilety.zapiszBilet(aIdSeansu, aMiejsce, aCena, aRodzajZnizki, aIdRezerwacji);
    }

    public String pobierzBilet(String aNumer) {
        return this._bilety.pobierzBilet(aNumer);
    }

    public boolean czyMoznaZwrocic(String aNumer) {
        return this._bilety.czyMoznaZwrocic(aNumer);
    }

    public boolean oznaczZwrot(String aNumer) {
        return this._bilety.oznaczZwrot(aNumer);
    }

    public void odnotujWydruk(String aNumer) {
        this._bilety.odnotujWydruk(aNumer);
    }

    public double pobierzWysokoscZnizki(String aRodzajZnizki) {
        return this._bilety.pobierzWysokoscZnizki(aRodzajZnizki);
    }

    public boolean czyMiejscaDostepne(String aIdSeansu, int[] aMiejsca) {
        return this._miejsca.czyMiejscaDostepne(aIdSeansu, aMiejsca);
    }

    public boolean zmienStanMiejsc(String aIdSeansu, int[] aMiejsca, String aNowyStan, int aStanowisko) {
        return this._miejsca.zmienStanMiejsc(aIdSeansu, aMiejsca, aNowyStan, aStanowisko);
    }
}
