package hva;

public class DuplicateAnimalException extends Exception{

    //private static final long serialVersionUID = 202111230910L;
    //não sei se é suposto colocar estes numeros

    private String _name;

    /* Animal key */
    private String _key;

    public DuplicateAnimalException(String key) {
        _key = key;
    }

    public String getAnimalName() {
        return _name;
    }

    public String getAnimalKey() {
        return _key;
    }
}
