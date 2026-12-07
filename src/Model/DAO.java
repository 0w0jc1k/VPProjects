package Model;

/**
 * Wzorzec Adapter (DAO): jedyna klasa komunikująca się z warstwą zasobów.
 * Symuluje operacje CRUD na bazie danych; klasy Modelu znają tylko interfejsy IDAO...
 */
public class DAO implements IDAOSeansów, IDAOMiejsc, IDAOBiletów, IDAORezerwacji, IDAOKlientów {

    public DAO() {
    }

    public void dodajWpisDoRejestruZdarzeń(String aZdarzenie) {
        throw new UnsupportedOperationException();
    }

    public String[] pobierzRepertuar() {
        throw new UnsupportedOperationException();
    }

    public String[] znajdźSeanse(String aTytuł) {
        throw new UnsupportedOperationException();
    }

    public String znajdźSeans(String aIdSeansu) {
        throw new UnsupportedOperationException();
    }

    public String dodajSeans(String aSeans) {
        throw new UnsupportedOperationException();
    }

    public void edytujSeans(String aSeans) {
        throw new UnsupportedOperationException();
    }

    public void usuńSeans(String aIdSeansu) {
        throw new UnsupportedOperationException();
    }

    public String[] znajdźMiejsca(String aIdSeansu) {
        throw new UnsupportedOperationException();
    }

    public void edytujMiejsce(String aIdSeansu, String aMiejsce) {
        throw new UnsupportedOperationException();
    }

    public String znajdźBilet(String aNumer) {
        throw new UnsupportedOperationException();
    }

    public String dodajBilet(String aBilet) {
        throw new UnsupportedOperationException();
    }

    public void edytujBilet(String aBilet) {
        throw new UnsupportedOperationException();
    }

    public String dodajPłatność(String aPłatność) {
        throw new UnsupportedOperationException();
    }

    public String znajdźRezerwację(String aIdRezerwacji) {
        throw new UnsupportedOperationException();
    }

    public String dodajRezerwację(String aRezerwacja) {
        throw new UnsupportedOperationException();
    }

    public void usuńRezerwację(String aIdRezerwacji) {
        throw new UnsupportedOperationException();
    }

    public String znajdźKlienta(String aIdKlienta) {
        throw new UnsupportedOperationException();
    }

    public String[] pobierzKlientów() {
        throw new UnsupportedOperationException();
    }

    public String dodajKlienta(String aKlient) {
        throw new UnsupportedOperationException();
    }

    public void edytujKlienta(String aKlient) {
        throw new UnsupportedOperationException();
    }

    public void usuńKlienta(String aIdKlienta) {
        throw new UnsupportedOperationException();
    }

    public String znajdźZniżkę(String aRodzaj) {
        throw new UnsupportedOperationException();
    }
}
