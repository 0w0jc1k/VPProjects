package Kontroler;

import Model.IModelMultikina;

/** Menu zarządzania danymi klientów; po każdej zmianie odświeża wyświetlone dane. */
public class MenuKlientow extends MenuZarzadzania {

    public MenuKlientow(IModelMultikina aModel) {
        super(new WyswietlenieKlientow(aModel));
        this._model = aModel;
    }
}
