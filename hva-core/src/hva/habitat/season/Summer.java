package hva.habitat.season;

import java.io.Serializable;

import hva.habitat.season.Season;
import hva.habitat.Tree;

public class Summer implements Season, Serializable {
  public Season nextSeason() {return new Fall();}
  public int obtainSeasonalEffort(Tree tree) {return tree.obtainSeasonalEffortSummer();}
  public String obtainBiologicalCycle(Tree tree) {return tree.obtainByologicalCycleSummer();}
  public int getSeasonCode() {return 1;}
}
