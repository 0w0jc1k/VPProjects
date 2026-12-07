package Model;

public interface IDAOMiejsc {

    public void dodajWpisDoRejestruZdarzeń(String aZdarzenie);

    public String[] znajdźMiejsca(String aIdSeansu);

    public void edytujMiejsce(String aIdSeansu, String aMiejsce);
}
