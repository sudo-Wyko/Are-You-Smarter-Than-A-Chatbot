package com.up.app.logic;

import java.util.Random;

/**
 * Represents an AI chatbot with subject-specific strengths and weaknesses.
 * Each chatbot has different success rates based on the question subject.
 */
public class Chatbot {
    private String name;
    private String strengthSubject;
    private String weaknessSubject;
    private boolean isRevealed;
    private Random random;

    public Chatbot(String name) {
        this.name = name;
        this.isRevealed = false;
        this.random = new Random();
        assignStats();
    }

    public void revealStats() {
        this.isRevealed = true;
    }

    public boolean calculateSuccess(String currentSubject) {
        double roll = random.nextDouble();

        if (currentSubject.equalsIgnoreCase(strengthSubject)) {
            return roll < 0.90;
        } else if (currentSubject.equalsIgnoreCase(weaknessSubject)) {
            return roll < 0.10;
        } else {
            // Neutral: 50% chance
            return roll < 0.50;
        }
    }

    public void assignStats() {
        enum Lesson {
            INTRO, PROCEDURAL, FUNCTIONAL, OOP, IMP_DEC, EVENT_DRIVEN, MAPPINGS
        }
        ;

        int strong_pick = (int) (Math.random() * Lesson.values().length);
        strengthSubject = Lesson.values()[strong_pick].toString();

        int weak_pick;
        do {
            weak_pick = (int) (Math.random() * Lesson.values().length);
        } while (weak_pick == strong_pick);

        weaknessSubject = Lesson.values()[weak_pick].toString();
    }

    public String getName() {
        return name;
    }

    public String getStrengthSubject() {
        return strengthSubject;
    }

    public String getWeaknessSubject() {
        return weaknessSubject;
    }

    public boolean isRevealed() {
        return isRevealed;
    }
}
