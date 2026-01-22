package com.example.Projet_Spring.service;

import org.springframework.stereotype.Service;

@Service
public class UserStoryActorExtractor {

    public String extractActor(String description) {
        if (description == null) return null;

        String lower = description.toLowerCase();

        // Pattern Agile classique : "en tant que X"
        int start = lower.indexOf("en tant que");
        if (start == -1) return null;

        start += "en tant que".length();

        int end = lower.indexOf(",", start);
        if (end == -1) {
            end = lower.indexOf(" je veux", start);
        }

        if (end == -1) return null;

        return description.substring(start, end).trim();
    }
}
