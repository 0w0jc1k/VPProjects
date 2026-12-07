package Kontroler;

import Model.IModelMultikina;

public class RejestratorStanuMiejsc implements IRejestratorStanuMiejsc {
    private IModelMultikina _model;
    private int _stanowisko;

    public RejestratorStanuMiejsc(IModelMultikina aModel, int aStanowisko) {
        this._model = aModel;
        this._stanowisko = aStanowisko;
    }

    public void zarejestruj(String aSeans, int[] aMiejsca, String aNowyStan) {
        throw new UnsupportedOperationException();
    }

    private void udostepnijStanMiejsc(String aSeans) {
        throw new UnsupportedOperationException();
    }
}
