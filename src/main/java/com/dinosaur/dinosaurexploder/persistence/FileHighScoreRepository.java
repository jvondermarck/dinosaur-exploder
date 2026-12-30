/*
 * SPDX-FileCopyrightText: 2026 jvondermarck
 * SPDX-License-Identifier: MIT
 */

package com.dinosaur.dinosaurexploder.persistence;

import com.dinosaur.dinosaurexploder.model.HighScore;
import com.dinosaur.dinosaurexploder.model.SaveData;

/** Real, file-backed implementation used in production. */
public class FileHighScoreRepository implements HighScoreRepository {
  private final SaveDataRepository saveRepo = new SaveDataRepository();

  @Override
  public HighScore load() {
    SaveData data = saveRepo.load();
    return new HighScore(data.getHighScores());
  }

  @Override
  public void save(HighScore highScore) {
    SaveData data = saveRepo.load();
    data.setHighScores(highScore.getAllScores());
    saveRepo.save(data);
  }
}
