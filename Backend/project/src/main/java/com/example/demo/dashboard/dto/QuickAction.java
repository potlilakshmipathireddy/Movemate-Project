package com.example.demo.dashboard.dto;

public class QuickAction {
    private String title;
    private String icon;
    private String route;

    public QuickAction(String title, String icon, String route) {
        this.title = title;
        this.icon = icon;
        this.route = route;
    }

    public String getTitle() { return title; }
    public String getIcon() { return icon; }
    public String getRoute() { return route; }
}