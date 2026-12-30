/*
 * SPDX-FileCopyrightText: 2026 jvondermarck
 * SPDX-License-Identifier: MIT
 */

package com.dinosaur.dinosaurexploder.utils;

import com.dinosaur.dinosaurexploder.model.HighScore;
import com.dinosaur.dinosaurexploder.model.TotalCoins;
import com.dinosaur.dinosaurexploder.persistence.FileHighScoreRepository;
import com.dinosaur.dinosaurexploder.persistence.FileTotalCoinsRepository;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class FileDataProvider implements DataProvider {
  @Override
  public HighScore getHighScore() {
    return new FileHighScoreRepository().load();
  }

  @Override
  public TotalCoins getTotalCoins() {
    return new FileTotalCoinsRepository().load();
  }
}
