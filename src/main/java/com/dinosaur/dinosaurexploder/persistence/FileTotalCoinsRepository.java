/*
 * SPDX-FileCopyrightText: 2026 jvondermarck
 * SPDX-License-Identifier: MIT
 */

package com.dinosaur.dinosaurexploder.persistence;

import com.dinosaur.dinosaurexploder.constants.GameConstants;
import com.dinosaur.dinosaurexploder.model.SaveData;
import com.dinosaur.dinosaurexploder.model.TotalCoins;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.*;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/** Real, file-backed implementation used in production. */
public class FileTotalCoinsRepository implements TotalCoinsRepository {

  private final SaveDataRepository saveRepo = new SaveDataRepository();

  @Override
  public TotalCoins load() {
    SaveData data = saveRepo.load();
    return new TotalCoins(data.getTotalCoins());
  }

  @Override
  public void save(TotalCoins totalCoins) {
    SaveData data = saveRepo.load();
    data.setTotalCoins(totalCoins.getTotal());
    saveRepo.save(data);
  }
}
