package org.yearup.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.yearup.models.Profile;
import org.yearup.service.ProfileService;

import java.security.Principal;


import org.yearup.models.Profile;
import org.yearup.service.ProfileService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.security.Principal;

@RestController
@RequestMapping("/profile")
public class ProfileController {

    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @GetMapping
    public ResponseEntity<Profile> getProfile(Principal principal) {

        Profile profile =
                profileService.getProfileByUsername(principal.getName());

        return ResponseEntity.ok(profile);
    }

    @PutMapping
    public ResponseEntity<Profile> updateProfile(
            Principal principal,
            @RequestBody Profile profile) {

        Profile updatedProfile =
                profileService.updateProfile(principal.getName(), profile);

        return ResponseEntity.ok(updatedProfile);
    }
}