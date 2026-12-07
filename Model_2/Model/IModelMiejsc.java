package Model_2.Model;

public interface IModelMiejsc {

	public boolean czyMiejscaDostepne(String aIdSeansu, int[] aMiejsca);

	public bolean zmienStanMiejsc(String aIdSeansu, int[] aMiejsca, String aNowyStan, int aStanowisko);

	public String pobierzStanSali(Object aIdSeansu);
}