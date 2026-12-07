package Model;

/** Wzorzec Fasada: jedyny interfejs, przez który Kontroler korzysta z komponentu Model. */
public interface IModelMultikina extends IModelRezerwacji, IModelBiletów, IModelMiejsc, IModelKlientów, IModelSeansów {
}
