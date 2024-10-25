package hva.habitat.season;

import java.io.Serializable;

import hva.habitat.season.Season;
import hva.habitat.Tree;

public class Spring implements Season, Serializable {
  public Season nextSeason() {return new Summer();}
  public int obtainSeasonalEffort(Tree tree) {return tree.obtainSeasonalEffortSpring();}
  public String obtainBiologicalCycle(Tree tree) {return tree.obtainByologicalCycleSpring();}
  public int getSeasonCode() {return 0;}
}
