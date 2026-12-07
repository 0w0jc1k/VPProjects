package Kontroler;

import Model.IModelMultikina;
import UrzadzeniaKasy.IUrzadzeniaKasy;

/** PU04 w wariancie sprzedaży na podstawie rezerwacji (PU04/F06): zmienia tylko trzy kroki algorytmu. */
public class SprzedawanieBiletowZRezerwacji extends SprzedawanieBiletow {
    private String _idRezerwacji;

    public SprzedawanieBiletowZRezerwacji(IModelMultikina aModel, IRejestratorStanuMiejsc aRejestrator,
                                          IUrzadzeniaKasy aUrzadzenia, NaliczenieZnizki aZnizki) {
        super(aModel, aRejestrator, aUrzadzenia, aZnizki);
    }

    protected void pobierzDane() {
        throw new UnsupportedOperationException();
    }

    protected boolean sprawdzWarunek() {
        throw new UnsupportedOperationException();
    }

    protected void zapiszOperacje() {
        throw new UnsupportedOperationException();
    }
}
