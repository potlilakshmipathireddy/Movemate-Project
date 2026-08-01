package com.example.demo.dashboard.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.example.demo.dashboard.dto.DashboardResponse;
import com.example.demo.dashboard.dto.QuickAction;
import com.example.demo.entity.UserInfo;
import com.example.demo.services.UserInfoService;

@Service
public class DashboardService {

    private final UserInfoService userInfoService;

    public DashboardService(UserInfoService userInfoService) {
        this.userInfoService = userInfoService;
    }

    public DashboardResponse getDashboard() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        
        String email = (authentication != null) ? authentication.getName() : null;
        UserInfo user = (email != null) ? userInfoService.findByEmail(email) : null;

        List<QuickAction> quickActions = new ArrayList<>();
        quickActions.add(new QuickAction("Find Accommodation", "home", "/accommodation"));
        quickActions.add(new QuickAction("Find Roommates", "people", "/roommates"));
        quickActions.add(new QuickAction("Local Guides", "map", "/guides"));
        quickActions.add(new QuickAction("Track Expenses", "wallet", "/expenses"));

        return new DashboardResponse(
                user != null && user.getName() != null ? user.getName() : "User",
                quickActions,
                0L,
                0L,
                0L,
                0L,
                new ArrayList<>(),
                new ArrayList<>()
        );
    }
}