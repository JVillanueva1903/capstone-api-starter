package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.Profile;
import org.yearup.repository.ProfileRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.repository.UserRepository;
import org.yearup.models.User;

@Service
public class ProfileService
{
    private final ProfileRepository profileRepository;
    private final UserRepository userRepository;
    public ProfileService(ProfileRepository profileRepository, UserRepository userRepository)
    {
        this.profileRepository = profileRepository;
        this.userRepository = userRepository;
    }

    public Profile create(Profile profile)
    {
        return profileRepository.save(profile);
    }

    public Profile getProfileByUsername(String name)
    {
        var user = userRepository.findByUsername(name);

        if (user == null)
        {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User not found"
            );
        }

        return getProfileByUserId(user.getId());
    }

    public Profile updateProfile(String name, Profile profile)
    {
        var user = userRepository.findByUsername(name);

        if (user == null)
        {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User not found"
            );
        }

        return updateProfile(user.getId(), profile);
    }
    public Profile getProfileByUserId(int userId) {

        return profileRepository.findByUserId(userId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Profile not found"
                        ));
    }

    public Profile updateProfile(int userId, Profile updatedProfile) {

        Profile existingProfile = getProfileByUserId(userId);

        existingProfile.setFirstName(updatedProfile.getFirstName());
        existingProfile.setLastName(updatedProfile.getLastName());
        existingProfile.setPhone(updatedProfile.getPhone());
        existingProfile.setEmail(updatedProfile.getEmail());
        existingProfile.setAddress(updatedProfile.getAddress());
        existingProfile.setCity(updatedProfile.getCity());
        existingProfile.setState(updatedProfile.getState());
        existingProfile.setZip(updatedProfile.getZip());

        return profileRepository.save(existingProfile);
    }
}
