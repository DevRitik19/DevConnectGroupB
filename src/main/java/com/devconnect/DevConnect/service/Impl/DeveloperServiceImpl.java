package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.service.DeveloperService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class DeveloperServiceImpl implements DeveloperService {

    private final DeveloperRepository developerRepository;

    DeveloperServiceImpl(DeveloperRepository developerRepository) {
        this.developerRepository = developerRepository;
    }

<<<<<<< HEAD

=======
>>>>>>> f2ece45c462cb73fadb78d78a5ec1bcc75f39505
    @Override
    public List<Developer> getAllDevelopers() {
        List<Developer> allDevelopers = developerRepository.findAll();

        return allDevelopers;

    }

    @Override
    public Developer getDeveloperByID(Long developerId) {
        try {
            Developer developer = developerRepository.getReferenceById(developerId);

            return developer;
        } catch (EntityNotFoundException e) {
            e.printStackTrace();

            return null;
        }
    }

    @Override
    public List<Developer> getDevelopersBySkill(String skill) {
        List<Developer> developersWithSkill = developerRepository.findDevelopersBySkill(skill);

        return developersWithSkill;
    }

    @Override
    public Developer addDeveloper(Developer newDeveloper) {
<<<<<<< HEAD
        //Duplicate Check
        if(developerRepository.findByEmailOrPhoneNumber(newDeveloper.getEmail(),
                newDeveloper.getPhoneNumber()).isPresent() ) {
            return null;
        }

=======
        // Duplicate Check
        if (developerRepository.findByEmailOrPhoneNumber(newDeveloper.getEmail(),
                newDeveloper.getPhoneNumber()).isPresent()) {
            return null;
        }

        newDeveloper.addSkill("React");
        newDeveloper.addSkill("Java");
        newDeveloper.addSkill("JavaScript");
        newDeveloper.addSkill("Python");
        newDeveloper.addSkill("Numpy");
>>>>>>> f2ece45c462cb73fadb78d78a5ec1bcc75f39505

        Developer savedDeveloper = developerRepository.save(newDeveloper);
        return savedDeveloper;
    }

    @Override
    public Developer replaceDeveloper(Long developerId, Developer newDeveloper) {
        return null;
    }

    @Override
    public Developer updateDeveloper(Long developerId, Map<String, Object> updatedValues) {
        return null;
    }
<<<<<<< HEAD
}
=======
}
>>>>>>> f2ece45c462cb73fadb78d78a5ec1bcc75f39505
