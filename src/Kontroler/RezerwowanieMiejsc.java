package Kontroler;

import Model.IModelMultikina;

/** Podklasa metody szablonowej: RezerwowanieMiejsc. */
public class RezerwowanieMiejsc extends OperacjaNaMiejscach {
    private String _daneKlienta;

    public RezerwowanieMiejsc(IModelMultikina aModel, IRejestratorStanuMiejsc aRejestrator) {
        super(aModel, aRejestrator);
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

    protected String nowyStan() {
        throw new UnsupportedOperationException();
    }

    protected String komunikatOdmowy() {
        throw new UnsupportedOperationException();
    }

    protected String komunikatSukcesu() {
        throw new UnsupportedOperationException();
    }
}
