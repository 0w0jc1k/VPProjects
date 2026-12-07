package Model;

public interface IDAOSeansów {

    public String[] pobierzRepertuar();

    public String[] znajdźSeanse(String aTytuł);

    public String znajdźSeans(String aIdSeansu);

    public String dodajSeans(String aSeans);

    public void edytujSeans(String aSeans);

    public void usuńSeans(String aIdSeansu);
}
