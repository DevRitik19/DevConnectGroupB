package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.model.Developer;

import java.util.List;
import java.util.Map;

public interface DeveloperService {

    /*
<<<<<<< HEAD
    Returns all the developers present in the Developer Store
=======
     * Returns all the developers present in the Developer Store
>>>>>>> f2ece45c462cb73fadb78d78a5ec1bcc75f39505
     */
    public List<Developer> getAllDevelopers();

    public Developer getDeveloperByID(Long developerId);

    public List<Developer> getDevelopersBySkill(String skill);

    public Developer addDeveloper(Developer newDeveloper);

    public Developer replaceDeveloper(Long developerId, Developer newDeveloper);

    public Developer updateDeveloper(Long developerId, Map<String, Object> updatedValues);

<<<<<<< HEAD
}
=======
}
>>>>>>> f2ece45c462cb73fadb78d78a5ec1bcc75f39505
