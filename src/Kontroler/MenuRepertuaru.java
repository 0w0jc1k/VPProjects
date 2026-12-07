package Kontroler;

import Model.IModelMultikina;

/** Menu zarządzania repertuarem; po każdej zmianie odświeża wyświetlony repertuar. */
public class MenuRepertuaru extends MenuZarzadzania {

    public MenuRepertuaru(IModelMultikina aModel) {
        super(new WyswietlenieRepertuaru(aModel));
        this._model = aModel;
    }
}
