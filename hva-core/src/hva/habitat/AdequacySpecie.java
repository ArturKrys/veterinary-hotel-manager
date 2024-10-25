package hva.habitat;

import hva.animal.Specie;

public class AdequacySpecie {
  private Specie _specie;
  private int _adequacy;

  // Constructor
  public AdequacySpecie(Specie specie, int adequacy) {
      _specie = specie;
      _adequacy = adequacy;
  }

  // Getters
  public Specie getSpecie() {
      return _specie;
  }

  public int getAdequacy() {
      return _adequacy;
  }

  // Setters
  public void setSpecie(Specie specie) {
      _specie = specie;
  }

  public void setAdequacy(int adequacy) {
      _adequacy = adequacy;
  }

  @Override
  public String toString() {
      return "AdequacySpecie{" +
              "_specie=" + _specie +
              ", _adequacy=" + _adequacy +
              '}';
  }
}
