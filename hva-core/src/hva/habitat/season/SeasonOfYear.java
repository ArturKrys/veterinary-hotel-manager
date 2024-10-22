package hva.habitat.season;

import java.io.Serializable;

import hva.habitat.season.Season;

public class SeasonOfYear implements Serializable{
  private Season _currentSeason = new Spring();

  public Season getSeason() { return _currentSeason; }

  public void changeSeason() { _currentSeason = _currentSeason.nextSeason(); }

  public Season getCurrentSeason() { return _currentSeason; }
}
