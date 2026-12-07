package Kontroler;

import Model.IModelMultikina;

/** Wspólna abstrakcja poleceń menu Kierownika (zarządzanie repertuarem i danymi klientów - PU08, PU09). */
public abstract class Polecenie {
    protected IModelMultikina _model;

    public Polecenie(IModelMultikina aModel) {
        this._model = aModel;
    }

    public abstract void wykonaj();
}
