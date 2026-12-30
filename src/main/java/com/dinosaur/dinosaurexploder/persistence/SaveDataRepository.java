/*
 * SPDX-FileCopyrightText: 2026 jvondermarck
 * SPDX-License-Identifier: MIT
 */

package com.dinosaur.dinosaurexploder.persistence;

import com.dinosaur.dinosaurexploder.constants.GameConstants;
import com.dinosaur.dinosaurexploder.model.SaveData;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SaveDataRepository {

    private static final Logger LOGGER = Logger.getLogger(SaveDataRepository.class.getName());


    public SaveData load(){
        File f = new File(GameConstants.SAVE_FILE);
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(f, SaveData.class);
        } catch (IOException e) {
            return new SaveData();
        }
    }

    public void save(SaveData data){
        File f = new File(GameConstants.SAVE_FILE);
        try{
            ObjectMapper mapper = new ObjectMapper();
            mapper.writeValue(f, data);
        } catch (IOException e){
            LOGGER.log(Level.SEVERE, "Error saving data: {0}", e.getMessage());
        }
    }
}
