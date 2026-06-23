package org.yearup.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.yearup.models.Profile;
import org.yearup.service.ProfileService;

@RestController
@RequestMapping("/profile")
public class ProfileController {
    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @GetMapping("{userId}")
    public ResponseEntity<Profile> getUserProfile(@PathVariable int userId){
        return profileService.getProfile(userId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("{userId}")
    public ResponseEntity<Profile> createUserProfile(@RequestBody Profile profile){
        return ResponseEntity.ok(profileService.create(profile));
    }
}
