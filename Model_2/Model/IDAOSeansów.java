package Model_2.Model;

public interface IDAOSeansów {

	public String[] pobierzRepertuar();

	public String[] znajdŸSeanse(String aTytu³);

	public String znajdŸSeans(String aIdSeansu);

	public String dodajSeans(String aSeans);

	public void edytujSeans(String aSeans);

	public void usuñSeans(String aIdSeansu);
}