package hva.habitat.season;

import java.io.Serializable;

import hva.habitat.season.Season;
import hva.habitat.Tree;

public class Winter implements Season, Serializable {
  public Season nextSeason() {return new Spring();}
  public int obtainSeasonalEffort(Tree tree) {return tree.obtainSeasonalEffortWinter();}
  public String obtainBiologicalCycle(Tree tree) {return tree.obtainByologicalCycleWinter();}
  public int getSeasonCode() {return 3;}
}
