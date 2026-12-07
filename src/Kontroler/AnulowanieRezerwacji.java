package Kontroler;

import Model.IModelMultikina;

/** Podklasa metody szablonowej: AnulowanieRezerwacji. */
public class AnulowanieRezerwacji extends OperacjaNaMiejscach {
    private String _idRezerwacji;

    public AnulowanieRezerwacji(IModelMultikina aModel, IRejestratorStanuMiejsc aRejestrator) {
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
