package Model;

public interface IModelMiejsc {

    public boolean czyMiejscaDostepne(String aIdSeansu, int[] aMiejsca);

    public boolean zmienStanMiejsc(String aIdSeansu, int[] aMiejsca, String aNowyStan, int aStanowisko);

    public String pobierzStanSali(String aIdSeansu);
}
