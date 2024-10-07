package hva;

public class Animal {
    private String _key;
    private String _name;
    private int _veterinarianCount;


    public Animal(String key, String name, int veterinarianCount) {
        _key = key;
        _name = name;
        _veterinarianCount = veterinarianCount;
    }

    /*----------- getters -----------*/
    public String getKey() {
        return _key;
    }

    public String getName() {
        return _name;
    }

    public int getVeterinarianCount() {
        return _veterinarianCount;
    }

    /*----------- setters -----------*/
    public void setKey(String key) {
        _key = key;
    }

    public void setName(String name) {
        _name = name;
    }

    public void setVeterinarianCount(int veterinarianCount) {
        _veterinarianCount = veterinarianCount;
    }

    public int calculateSatisfaction() {return 0;}

    public void registerVaccine(/*Vaccine vaccine*/){};

    public int getAdequacy(/*Specie specie*/){return 0;}
    


}
