package com.example.demo.services;


import org.springframework.stereotype.Service;


import com.example.demo.entity.UpdateProfileRequest;
import com.example.demo.entity.UserInfo;
import com.example.demo.entity.UserProfile;
import com.example.demo.entity.UserProfileRequest;
import com.example.demo.repository.UserInfoRepository;
import com.example.demo.repository.UserProfileRepository;

@Service
public class UserProfileService {

    private final UserProfileRepository userProfileRepository;
    private final UserInfoRepository userInfoRepository;

    public UserProfileService(UserProfileRepository userProfileRepository,
                              UserInfoRepository userInfoRepository) {
        this.userProfileRepository = userProfileRepository;
        this.userInfoRepository = userInfoRepository;
    }

    // Create Profile
    public String createProfile(UserProfileRequest request, String email) {

        UserInfo user = userInfoRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (userProfileRepository.findByUser(user).isPresent()) {
            throw new RuntimeException("Profile already exists");
        }

        UserProfile profile = new UserProfile();

        profile.setUser(user);
        profile.setFullName(request.getFullName());
        profile.setAge(request.getAge());
        profile.setGender(request.getGender());

        profile.setCurrentCity(request.getCurrentCity());
        profile.setPreferredCity(request.getPreferredCity());

        profile.setFoodPreference(request.getFoodPreference());
        profile.setPreferredLanguage(request.getPreferredLanguage());

        profile.setBudgetRange(request.getBudgetRange());
        profile.setPurposeOfStay(request.getPurposeOfStay());

        userProfileRepository.save(profile);

        return "Profile Created Successfully";
    }

    // Get Profile
    public UserProfile getProfile(String email) {

        UserInfo user = userInfoRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return userProfileRepository.findByUser(user).orElse(null);
    }
    public String updateProfile(UpdateProfileRequest request, String email) {

        UserInfo user = userInfoRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserProfile profile = userProfileRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Profile not found"));

        profile.setFullName(request.getFullName());
        profile.setAge(request.getAge());
        profile.setGender(request.getGender());

        profile.setCurrentCity(request.getCurrentCity());
        profile.setPreferredCity(request.getPreferredCity());

        profile.setFoodPreference(request.getFoodPreference());
        profile.setPreferredLanguage(request.getPreferredLanguage());

        profile.setBudgetRange(request.getBudgetRange());
        profile.setPurposeOfStay(request.getPurposeOfStay());

        profile.setProfileImage(request.getProfileImage());

        userProfileRepository.save(profile);

        return "Profile Updated Successfully";
    }
    
}