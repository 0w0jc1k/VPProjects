package Model_2.Model;

public interface IDAOBiletów {

	public String znajdŸBilet(String aNumer);

	public String dodajBilet(String aBilet);

	public void edytujBilet(String aBilet);

	public String dodajP³atnoœæ(String aP³atnoœæ);

	public String znajdŸZni¿kê(String aRodzaj);
}