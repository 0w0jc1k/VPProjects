package Kontroler;

/** Symulacja warstwy prezentacji (wyjście): komunikaty dla użytkownika są wypisywane w terminalu. */
public abstract class PrzekazanieInformacjiUzytkownikowi {

    public static void przekazanieInformacji(String aInformacja) {
        System.out.println(aInformacja);
    }
}
