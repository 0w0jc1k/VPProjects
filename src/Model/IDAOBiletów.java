package Model;

public interface IDAOBiletów {

    public String znajdźBilet(String aNumer);

    public String dodajBilet(String aBilet);

    public void edytujBilet(String aBilet);

    public String dodajPłatność(String aPłatność);

    public String znajdźZniżkę(String aRodzaj);
}
