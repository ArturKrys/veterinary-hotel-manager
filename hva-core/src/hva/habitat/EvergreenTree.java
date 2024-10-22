package hva.habitat;

import hva.habitat.season.SeasonOfYear;

public class EvergreenTree extends Tree{

  public EvergreenTree(String key, String name, int age, int cleaningDificulty, SeasonOfYear seasonOFyear) {
    super(key, name, age, cleaningDificulty, seasonOFyear);
  }

  public int obtainSeasonalEffortSpring() {return 1;}
  public int obtainSeasonalEffortSummer() {return 1;}
  public int obtainSeasonalEffortFall() {return 1;}
  public int obtainSeasonalEffortWinter() {return 2;}

  public String obtainByologicalCycleSpring() {return "GERARFOLHAS";}
  public String obtainByologicalCycleSummer() {return "COMFOLHAS";}
  public String obtainByologicalCycleFall() {return "COMFOLHAS";}
  public String obtainByologicalCycleWinter() {return "LARGARFOLHAS";}

  public String getTipo() {return "PERENE";}
}
