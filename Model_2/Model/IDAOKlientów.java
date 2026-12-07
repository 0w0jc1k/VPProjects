package Model_2.Model;

public interface IDAOKlientów {

	public String znajdŸKlienta(String aIdKlienta);

	public String[] pobierzKlientów();

	public String dodajKlienta(String aKlient);

	public void edytujKlienta(String aKlient);

	public void usuñKlienta(String aIdKlienta);
}