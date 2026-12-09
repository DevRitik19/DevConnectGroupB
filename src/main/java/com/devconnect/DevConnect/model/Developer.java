package com.devconnect.DevConnect.model;

<<<<<<< HEAD
import com.fasterxml.jackson.annotation.JsonIgnore;
=======
>>>>>>> f2ece45c462cb73fadb78d78a5ec1bcc75f39505
import jakarta.persistence.*;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


/**
 * Developer is a JPA entity mapped to the "developers" table.
 * Hibernate will create/manage this table based on our annotations.
 */
@Entity
@Table(name = "developers")
//@IdClass(DeveloperId.class)
public class Developer {

//    @EmbeddedId
//    private DeveloperId developerId;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "developer_id")
    private Long developerId;

    @Column(name = "name",
            nullable = false)
    private String name;

    @Column(name = "email",
            nullable = false,
            unique = true)
    private String email;

    @Column(name = "phone_number",
            nullable = false,
            unique = true)
    private String phoneNumber;

    @Column(name = "bio",
            nullable = false)
    private String bio;

    private String city;

<<<<<<< HEAD
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "developer_skills", //Join Table Name
            joinColumns = @JoinColumn(name = "developer_id"), //FK pointing to this(Developer) entity
            inverseJoinColumns = @JoinColumn(name = "skill_id")
     )
    private List<Skill> skills;
=======
    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "developer_skills",
            joinColumns = @JoinColumn(name = "developer_id"))
    private List<String> skills;
>>>>>>> f2ece45c462cb73fadb78d78a5ec1bcc75f39505

    @Column(name = "linkedin_url",
            unique = true)
    private String linkedInURL;

    @Column(name = "github_url",
            unique = true)
    private String githubInURL;
    private Double yearsOfExperience;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

<<<<<<< HEAD
    // One to Many with projects
    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Project> ownedProjects = new ArrayList<>();

    @OneToMany(mappedBy = "developer", cascade = CascadeType.ALL)
    private List<ProjectMember> enrolledProjects = new ArrayList<>();

=======
>>>>>>> f2ece45c462cb73fadb78d78a5ec1bcc75f39505
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }


    public Developer() { // Required by JPA — must have no-arg constructor
    }

    public Developer(Long developerId, String name, String email) {
        this.developerId = developerId;
        this.name = name;
        this.email = email;
        this.skills = new ArrayList<>();
        createdAt = LocalDateTime.now();
    }

    public Developer(Long developerId, String name, String email, String phoneNumber) {
        this.developerId = developerId;
        this.name = name;
        this.email = email;
        this.skills = new ArrayList<>();
        this.phoneNumber = phoneNumber;
        createdAt = LocalDateTime.now();
    }

    // ─── Getters and Setters ─────────────────────────────────────
    public Long getDeveloperId() {
        return developerId;
    }

    public void setDeveloperId(Long developerId) {
        this.developerId = developerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

<<<<<<< HEAD
    public List<Skill> getSkills() {
=======
    public List<String> getSkills() {
>>>>>>> f2ece45c462cb73fadb78d78a5ec1bcc75f39505
        return skills;
    }

    // Is this method safe?
<<<<<<< HEAD
    public void setSkills(List<Skill> skills) {
=======
    public void setSkills(List<String> skills) {
>>>>>>> f2ece45c462cb73fadb78d78a5ec1bcc75f39505
        if (this.skills == null) {
            this.skills = new ArrayList<>();
        }

        this.skills.addAll(skills);

    }

<<<<<<< HEAD
    public void addSkill(Skill skill) {
=======
    public void addSkill(String skill) {
>>>>>>> f2ece45c462cb73fadb78d78a5ec1bcc75f39505
        if (skills == null) {
            skills = new ArrayList<>();
        }
        this.skills.add(skill);
    }

<<<<<<< HEAD
    public void addSkills(List<Skill> skills) {
=======
    public void addSkills(List<String> skills) {
>>>>>>> f2ece45c462cb73fadb78d78a5ec1bcc75f39505
        if (skills == null) {
            this.skills = skills;
        } else {
            this.skills.addAll(skills);
        }
    }

    public String getLinkedInURL() {
        return linkedInURL;
    }

    public void setLinkedInURL(String linkedInURL) {
        this.linkedInURL = linkedInURL;
    }

    public String getGithubInURL() {
        return githubInURL;
    }

    public void setGithubInURL(String githubInURL) {
        this.githubInURL = githubInURL;
    }

    public Double getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(Double yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
<<<<<<< HEAD

    public List<Project> getOwnedProjects() {
        return ownedProjects;
    }

    public void setOwnedProjects(List<Project> ownedProjects) {
        this.ownedProjects = ownedProjects;
    }

    public List<ProjectMember> getEnrolledProjects() {
        return enrolledProjects;
    }

    public void setEnrolledProjects(List<ProjectMember> enrolledProjects) {
        this.enrolledProjects = enrolledProjects;
    }
}
=======
}
>>>>>>> f2ece45c462cb73fadb78d78a5ec1bcc75f39505
