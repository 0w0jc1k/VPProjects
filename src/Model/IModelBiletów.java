package Model;

public interface IModelBiletów {

    public double pobierzCene(String aIdSeansu);

    public String zapiszPlatnosc(double aCena);

    public String zapiszBilet(String aIdSeansu, int aMiejsce, double aCena, String aRodzajZnizki, String aIdRezerwacji);

    public String pobierzBilet(String aNumer);

    public boolean czyMoznaZwrocic(String aNumer);

    public boolean oznaczZwrot(String aNumer);

    public void odnotujWydruk(String aNumer);

    public double pobierzWysokoscZnizki(String aRodzajZnizki);
}
