package Kontroler;

import Model.IModelMultikina;
import UrzadzeniaKasy.IUrzadzeniaKasy;

/** Podklasa metody szablonowej: PU04 Sprzedawanie biletów (rozszerzają go PU05, PU06, PU10 i PU11). */
public class SprzedawanieBiletow extends OperacjaNaMiejscach {
    private IUrzadzeniaKasy _urzadzenia;
    private NaliczenieZnizki _znizki;
    protected double _cenaPodstawowa;
    protected double _cenaDoZaplaty;

    public SprzedawanieBiletow(IModelMultikina aModel, IRejestratorStanuMiejsc aRejestrator,
                               IUrzadzeniaKasy aUrzadzenia, NaliczenieZnizki aZnizki) {
        super(aModel, aRejestrator);
        this._urzadzenia = aUrzadzenia;
        this._znizki = aZnizki;
    }

    protected void pobierzDane() {
        throw new UnsupportedOperationException();
    }

    protected boolean sprawdzWarunek() {
        throw new UnsupportedOperationException();
    }

    protected boolean zatwierdz() {
        throw new UnsupportedOperationException();
    }

    protected void zapiszOperacje() {
        throw new UnsupportedOperationException();
    }

    protected String nowyStan() {
        throw new UnsupportedOperationException();
    }

    protected void poRejestracji() {
        throw new UnsupportedOperationException();
    }

    protected String komunikatOdmowy() {
        throw new UnsupportedOperationException();
    }

    protected String komunikatSukcesu() {
        throw new UnsupportedOperationException();
    }

    private String generujBilet() {
        throw new UnsupportedOperationException();
    }
}
