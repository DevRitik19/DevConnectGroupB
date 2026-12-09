package com.devconnect.DevConnect.controller;

import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/developers")
public class DeveloperController {

    /*
<<<<<<< HEAD
    Constructor Injection
=======
     * Constructor Injection
>>>>>>> f2ece45c462cb73fadb78d78a5ec1bcc75f39505
     */
    private final DeveloperService developerService;

    public DeveloperController(DeveloperService developerService) {
        this.developerService = developerService;
    }

<<<<<<< HEAD

=======
>>>>>>> f2ece45c462cb73fadb78d78a5ec1bcc75f39505
    @GetMapping
    public ResponseEntity<List<Developer>> getAllDevelopers() {
        List<Developer> allDevelopers = developerService.getAllDevelopers();

<<<<<<< HEAD
        if(allDevelopers == null || allDevelopers.isEmpty()) {
=======
        if (allDevelopers == null || allDevelopers.isEmpty()) {
>>>>>>> f2ece45c462cb73fadb78d78a5ec1bcc75f39505
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(allDevelopers);
    }

    // Path Variable
    @GetMapping("/{id}")
    public ResponseEntity<Developer> getDeveloperByID(@PathVariable Long id) {
        Developer developer = developerService.getDeveloperByID(id);

<<<<<<< HEAD
        if(developer == null) {
=======
        if (developer == null) {
>>>>>>> f2ece45c462cb73fadb78d78a5ec1bcc75f39505
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(developer);

    }

    @GetMapping("/search")
    public ResponseEntity<List<Developer>> getDevelopersBySkill(
            @RequestParam String skill,
            @RequestParam(required = false) String name,
<<<<<<< HEAD
            @RequestParam(defaultValue = "0") int cpunt
    ) {

        List<Developer> developerWithSkills = developerService.getDevelopersBySkill(skill);

        if(developerWithSkills == null || developerWithSkills.isEmpty()) {
=======
            @RequestParam(defaultValue = "0") int cpunt) {

        List<Developer> developerWithSkills = developerService.getDevelopersBySkill(skill);

        if (developerWithSkills == null || developerWithSkills.isEmpty()) {
>>>>>>> f2ece45c462cb73fadb78d78a5ec1bcc75f39505
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(developerWithSkills);
    }

    @PostMapping
    public ResponseEntity<Developer> addDeveloper(@RequestBody Developer developer) {

        Developer newDeveloper = developerService.addDeveloper(developer);

<<<<<<< HEAD
        if(newDeveloper == null)
        {
=======
        if (newDeveloper == null) {
>>>>>>> f2ece45c462cb73fadb78d78a5ec1bcc75f39505
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(newDeveloper);

    }

<<<<<<< HEAD
//    @PostMapping()
//    public ResponseEntity<Developer> createDeveloper(@RequestBody Developer developer) {
//        developer.setId(idCounter.getAndIncrement());
//        developers.put(developer.getId(), developer);
//        return ResponseEntity.status(HttpStatus.CREATED).build();
//    }

=======
    // @PostMapping()
    // public ResponseEntity<Developer> createDeveloper(@RequestBody Developer
    // developer) {
    // developer.setId(idCounter.getAndIncrement());
    // developers.put(developer.getId(), developer);
    // return ResponseEntity.status(HttpStatus.CREATED).build();
    // }
>>>>>>> f2ece45c462cb73fadb78d78a5ec1bcc75f39505

    @PutMapping("/{id}")
    public ResponseEntity<Developer> replaceDeveloper(@PathVariable Long id, @RequestBody Developer developer) {

        Developer newDeveloper = developerService.replaceDeveloper(id, developer);

<<<<<<< HEAD
        if(newDeveloper == null) {
=======
        if (newDeveloper == null) {
>>>>>>> f2ece45c462cb73fadb78d78a5ec1bcc75f39505
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(newDeveloper);

    }

    @PatchMapping("/{id}")
    public ResponseEntity<Developer> updateDeveloper(@PathVariable Long developerId,
<<<<<<< HEAD
                                                     Map<String, Object> updatedValues) {
        return ResponseEntity.ok(developerService.updateDeveloper(developerId, updatedValues));
    }


}
=======
            Map<String, Object> updatedValues) {
        return ResponseEntity.ok(developerService.updateDeveloper(developerId, updatedValues));
    }

}
>>>>>>> f2ece45c462cb73fadb78d78a5ec1bcc75f39505
