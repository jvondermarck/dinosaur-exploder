/*
 * SPDX-FileCopyrightText: 2026 jvondermarck
 * SPDX-License-Identifier: MIT
 */

package com.dinosaur.dinosaurexploder.model;

import java.util.HashMap;
import java.util.Map;

public class SaveData {

    private Map<String, Integer> highScores = new HashMap<>();
    private int totalCoins=0;

    public Map<String, Integer> getHighScores(){
        return highScores;
    }

    public void setHighScores(Map<String, Integer> highScores){
        this.highScores=highScores;
    }

    public void setTotalCoins(int totalCoins){
        this.totalCoins = totalCoins;
    }

    public int getTotalCoins(){
        return totalCoins;
    }

}
