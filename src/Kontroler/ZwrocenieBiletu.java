package Kontroler;

import Model.IModelMultikina;

/** Podklasa metody szablonowej: ZwrocenieBiletu. */
public class ZwrocenieBiletu extends OperacjaNaMiejscach {
    private String _numerBiletu;

    public ZwrocenieBiletu(IModelMultikina aModel, IRejestratorStanuMiejsc aRejestrator) {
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
