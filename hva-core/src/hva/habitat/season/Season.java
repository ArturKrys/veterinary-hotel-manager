package hva.habitat.season;

import hva.habitat.Tree;

public interface Season {
  public Season nextSeason();
  public int obtainSeasonalEffort(Tree tree);
  public String obtainBiologicalCycle(Tree tree);
  public int getSeasonCode();
}
