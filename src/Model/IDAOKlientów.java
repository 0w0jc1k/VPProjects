package Model;

public interface IDAOKlientów {

    public String znajdźKlienta(String aIdKlienta);

    public String[] pobierzKlientów();

    public String dodajKlienta(String aKlient);

    public void edytujKlienta(String aKlient);

    public void usuńKlienta(String aIdKlienta);
}
