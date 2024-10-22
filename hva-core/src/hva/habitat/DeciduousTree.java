package hva.habitat;

import hva.habitat.season.SeasonOfYear;

public class DeciduousTree extends Tree{

  public DeciduousTree(String key, String name, int age, int cleaningDificulty, SeasonOfYear seasonOFyear) {
    super(key, name, age, cleaningDificulty, seasonOFyear);
  }

  public int obtainSeasonalEffortSpring() {return 1;}
  public int obtainSeasonalEffortSummer() {return 2;}
  public int obtainSeasonalEffortFall() {return 5;}
  public int obtainSeasonalEffortWinter() {return 0;}

  public String obtainByologicalCycleSpring() {return "GERARFOLHAS";}
  public String obtainByologicalCycleSummer() {return "COMFOLHAS";}
  public String obtainByologicalCycleFall() {return "LARGARFOLHAS";}
  public String obtainByologicalCycleWinter() {return "SEMFOLHAS";}

  public String getTipo() {return "CADUCA";}
}
