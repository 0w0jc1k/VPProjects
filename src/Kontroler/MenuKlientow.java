package Kontroler;

import Model.IModelMultikina;

//Po każdej zmianie menu Klientów jest odświeżane, żeby wyświetlało aktualną listę klientów.
public class MenuKlientow extends MenuZarzadzania {

    public MenuKlientow(IModelMultikina aModel) {
        super(new WyswietlenieKlientow(aModel));
        this._model = aModel;
    }
}
