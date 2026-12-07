package Kontroler;

import Model.IModelMultikina;

//Po każdej zmianie w repertuarze menu jest odświeżane, aby wyświetlało aktualny repertuar.
public class MenuRepertuaru extends MenuZarzadzania {

    public MenuRepertuaru(IModelMultikina aModel) {
        super(new WyswietlenieRepertuaru(aModel));
        this._model = aModel;
    }
}
