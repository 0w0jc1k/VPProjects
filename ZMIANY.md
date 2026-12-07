# Zadanie 4 – poprawiony kod (folder `src`)

Wygenerowany kod z Visual Paradigm (`Kontroler_2`, `Model_2`, `IUrzadzeniaKasy`) zostal nietkniety.
Poprawiona wersja jest w `src` (pakiety `Kontroler`, `Model`, `UrzadzeniaKasy`, kodowanie UTF-8).

## Jak uruchomic
- Terminal w folderze VPProjects: `uruchom.bat`
- albo VS Code: otworz `src\Kontroler\SystemZarzadzaniaMultikinem.java` i uruchom `main`.

Oczekiwany wynik:
    System zarządzania multikinem rozpoczął działanie.
    Dane testowe: seans 'Diuna', miejsca [5, 6], zniżka: studencka.
    PU04 Sprzedawanie biletów: operacja jeszcze niezaimplementowana (UnsupportedOperationException).
    System zarządzania multikinem zakończył działanie.

## Co poprawiono w kodzie wzgledem wygenerowanego (i dlaczego)
1. Pakiety: `Kontroler_2.Kontroler` -> `Kontroler`, `Model_2.Model` -> `Model`, `IUrzadzeniaKasy` -> `UrzadzeniaKasy`
   (instrukcja wymaga pakietu o nazwie komponentu; pakiet i interfejs `IUrzadzeniaKasy` mialy te sama nazwe).
2. Usunieto zdublowany `IModelMultikina` z pakietu `Widok`; Kontroler uzywa `Model.IModelMultikina`.
3. Dodano brakujace `import`y i usunieto bledne (`Kontroler.Widok.IUrzadzeniaKasy`, `Kontroler.Kontroler.NaliczenieZnizki`).
4. `DAO` realizuje wszystkie 5 interfejsow `IDAO...` (wygenerowano tylko `IDAORezerwacji`).
5. `DekoratorMiejsca` realizuje `IMiejsce`; `FabrykaMiejscaSprzedanego` realizuje `IFabrykaMiejsca`.
6. `IModelMiejsc`: `bolean` -> `boolean`; `pobierzStanSali(Object)` -> `pobierzStanSali(String)`.
7. `SprzedawanieBiletowZRezerwacji.pobierzDane()` zwracalo `String` (nadpisywana metoda jest `void`) -> `void`.
8. `DAO.znajdzZnizke` vs `IDAOBiletów.znajdźZniżkę` -> jedna nazwa `znajdźZniżkę`.
9. Usunieto duplikaty/literowki: `ModelMultikina.pobirzRepertuar`, drugi `pobierzStanSali`, `GrupaMiejsc.czyDostępne`.
10. `FabrykaMiejscaSprzedanego.dataSprzedaży()` (operacja) -> atrybut `_dataSprzedaży`.
11. Kolekcje `Vector<Bilet[]>` -> `Vector<Bilet>` (tak samo Klient, Rezerwacja, Seans, IMiejsce); `ObsługaMiejsc._obserwatorzy` jako `ArrayList`.
12. Konstruktory przypisuja atrybuty (wczesniej rzucaly wyjatek), a podklasy maja konstruktory wolajace `super(...)`
    (bez tego Java nie kompiluje klas dziedziczacych po klasie z konstruktorem z parametrami).
13. Dzialajace elementy potrzebne do uruchomienia: `main`, `ModelMultikina()` (tworzy DAO, klasy Obsługa..., obserwatorow),
    `ObsługaMiejsc.dodajObserwatora/usunObserwatora`, `Znizka.ustawNastepne`,
    `PrzekazanieInformacjiUzytkownikowi.przekazanieInformacji` (wypisanie w terminalu).
14. Operacje realizujace przypadki uzycia zostaly szkieletami z `UnsupportedOperationException` (tak wymaga instrukcja);
    wyjatek obsluguje `main` w miejscu wywolania.

## Co trzeba poprawic w Visual Paradigm, zeby diagram = kod
- Nazwy pakietow: `Kontroler`, `Model`, `UrzadzeniaKasy`; usunac pakiet `Widok` i uzyc jednego `IModelMultikina` z pakietu `Model`.
- Realizacje: DAO -> IDAOSeansów, IDAOMiejsc, IDAOBiletów, IDAOKlientów; DekoratorMiejsca -> IMiejsce; FabrykaMiejscaSprzedanego -> IFabrykaMiejsca
  (musza byc relacje Realization, nie zaleznosci).
- IModelMiejsc / ObsługaMiejsc: `pobierzStanSali(idSeansu : String)`; `zmienStanMiejsc ... : boolean`.
- ModelMultikina: usunac `pobirzRepertuar` i drugie `pobierzStanSali(Object)`. GrupaMiejsc: usunac `czyDostępne` (z „ę”).
- SprzedawanieBiletowZRezerwacji: `#pobierzDane() : void`.
- DAO i IDAOBiletów: ta sama nazwa operacji (`znajdźZniżkę`).
- FabrykaMiejscaSprzedanego: `-dataSprzedaży : String` jako atrybut.
- Atrybuty kolekcji: typ `Bilet` (itd.) + liczność `0..*` (generator zrobil z tego `Bilet[]`).
- Dopisac konstruktory podklas (Polecenie i jego 8 podklas, AnulowanieRezerwacji, RezerwowanieMiejsc, ZwrocenieBiletu,
  SprzedawanieBiletow, SprzedawanieBiletowZRezerwacji, KontrolerKierownikaMultikina, MenuRepertuaru, MenuKlientow).
- Po tych zmianach wygenerowac kod ponownie i porownac z `src`.
