package Model;

public interface IModelKlientów {

    public String[] znajdzKlientow(String aKlient);

    public String[] pobierzKlientow();

    public String dodajKlienta(String[] aDane);

    public boolean zmienKlienta(String aIdKlienta, String[] aDane);

    public boolean usunKlienta(String aIdKlienta);
}
