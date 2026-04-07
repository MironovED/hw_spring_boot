package ru.netology.hw_spring_boot.profiles;

public class DevProfile implements SystemProfile{

    @Override
    public String getProfile() {
        return "Current profile is dev";
    }
}
