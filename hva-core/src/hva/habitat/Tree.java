package hva.habitat;

import hva.habitat.Habitat;
import hva.habitat.season.SeasonOfYear;
import java.io.*;
import java.lang.Math;

public abstract class Tree implements Serializable {
    private String _key;
    private String _name;
    private int _age;
    private int _cleaningDificulty;
    private byte _seasonCounter = 0;
    private SeasonOfYear _seasonOfYear;
    private Habitat _habitat;

    public Tree(String key, String name, int age, int cleaningDificulty, SeasonOfYear seasonOfYear) {
        _key = key;
        _name = name;
        _age = age;
        _cleaningDificulty = cleaningDificulty;
        _seasonOfYear = seasonOfYear;
    }

    public void updateSeasonCounter() {
      _seasonCounter++;
      if (_seasonCounter == 4) {
        _seasonCounter = 0;
        _age++;
      }
    }

    public double calculateCleaningEffort() {
      return _cleaningDificulty * _seasonOfYear.getSeason().obtainSeasonalEffort(this) * Math.log(_age + 1);
    }

    public abstract int obtainSeasonalEffortSpring();
    public abstract int obtainSeasonalEffortSummer();
    public abstract int obtainSeasonalEffortFall();
    public abstract int obtainSeasonalEffortWinter();

    public abstract String obtainByologicalCycleSpring();
    public abstract String obtainByologicalCycleSummer();
    public abstract String obtainByologicalCycleFall();
    public abstract String obtainByologicalCycleWinter();


    /* getters */
    public String getKey() { return _key; }

    /* setters */
    public void setHabitat(Habitat habitat) {
        _habitat = habitat;
    }

    public abstract String getTipo();

    @Override
    public String toString() {
        return "ÁRVORE|" + _key +
                     "|" + _name +
                     "|" + _age +
                     "|" + _cleaningDificulty +
                     "|" + getTipo() +
                     "|" + _seasonOfYear.getSeason().obtainBiologicalCycle(this);
    }
}
