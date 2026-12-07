package Kontroler;

/** Usługi Kontrolera dla Kierownika: te same co Sprzedawcy oraz zarządzanie repertuarem i klientami. */
public interface IKontrolerKierownikaMultikina extends IKontrolerSprzedawcy {

    public void zarzadzanieRepertuarem();

    public void zarzadzanieDanymiKlientow();
}
