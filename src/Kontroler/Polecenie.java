package Kontroler;

import Model.IModelMultikina;

public abstract class Polecenie {
    protected IModelMultikina _model;

    public Polecenie(IModelMultikina aModel) {
        this._model = aModel;
    }

    public abstract void wykonaj();
}
