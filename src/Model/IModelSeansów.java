package Model;

public interface IModelSeansów {

    public String[] znajdzSeanse(String aTytul);

    public String[] pobierzRepertuar();

    public boolean czySalaWolna(int aNrSali, String aTermin);

    public String dodajSeans(String[] aDane);

    public boolean zmienSeans(String aIdSeansu, String[] aDane);

    public boolean usunSeans(String aIdSeansu);
}
