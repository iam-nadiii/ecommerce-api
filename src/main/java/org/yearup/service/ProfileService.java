package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.Profile;
import org.yearup.repository.ProfileRepository;

import java.util.Optional;

@Service
public class ProfileService
{
    private final ProfileRepository profileRepository;

    public ProfileService(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    public Profile create(Profile profile) {
        return profileRepository.save(profile);
    }

    public Optional<Profile> getProfile(int userId){
        return profileRepository.findById(userId);
    }

    public Optional<Profile> updateProfile(int userId, Profile updatedProfile){
        return profileRepository.findById(userId).map(existingProfile ->{
                    existingProfile.setAddress(updatedProfile.getAddress());
                    existingProfile.setCity(updatedProfile.getCity());
                    existingProfile.setEmail(updatedProfile.getEmail());
                    existingProfile.setState(updatedProfile.getState());
                    existingProfile.setPhone(updatedProfile.getPhone());
                    existingProfile.setFirstName(updatedProfile.getFirstName());
                    existingProfile.setLastName(updatedProfile.getLastName());
                    existingProfile.setZip(updatedProfile.getZip());
                    return profileRepository.save(existingProfile);
                });

        }
    }

