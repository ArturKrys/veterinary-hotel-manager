package hva.habitat.season;

import java.io.Serializable;

import hva.habitat.season.Season;
import hva.habitat.Tree;

public class Fall implements Season, Serializable {
  public Season nextSeason() {return new Winter();}
  public int obtainSeasonalEffort(Tree tree) {return tree.obtainSeasonalEffortFall();}
  public String obtainBiologicalCycle(Tree tree) {return tree.obtainByologicalCycleFall();}
  public int getSeasonCode() {return 2;}
}
