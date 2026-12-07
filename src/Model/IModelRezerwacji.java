package Model;

public interface IModelRezerwacji {

    public String dodajRezerwacje(String aIdSeansu, int[] aMiejsca, String aDaneKlienta);

    public String znajdzRezerwacje(String aRezer);

    public boolean usunRezerwacje(String aIdRezerwacji);
}
