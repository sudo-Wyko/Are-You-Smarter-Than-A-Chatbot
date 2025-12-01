package com.up.app.utils;

import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.net.URL;

public class SoundManager {

    private MediaPlayer musicPlayer;
    private double musicVolume;
    private double sfxVolume;

    public void playBackgroundMusic(String fileName) {
        try {
            URL resource = getClass().getResource(fileName);

            if (resource == null) {
                System.out.println("Error: Music file not found at " + fileName);
                return;
            }

            Media sound = new Media(resource.toExternalForm());

            if (musicPlayer != null) {
                musicPlayer.stop();
            }

            musicPlayer = new MediaPlayer(sound);
            musicVolume = 0.5;
            sfxVolume = 0.5;

            musicPlayer.setCycleCount(MediaPlayer.INDEFINITE);
            musicPlayer.setVolume(musicVolume);
            musicPlayer.play();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void stopMusic() {
        if (musicPlayer != null) {
            musicPlayer.stop();
        }
    }

    public void playSFX(String fileName) {
        try {
            URL resource = getClass().getResource(fileName);
            if (resource == null) {
                System.out.println("SFX Missing: " + fileName);
                return;
            }

            AudioClip clip = new AudioClip(resource.toExternalForm());
            clip.setVolume(sfxVolume);
            clip.play();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public double getMusicVolume() {
        return musicVolume;
    }

    public void setMusicVolume(double volume) {
        if (musicPlayer != null) {
            musicPlayer.setVolume(volume);
            musicVolume = volume;
        }
    }

    public double getSFXVolume() {
        return sfxVolume;
    }

    public void setSFXVolume(double volume) {
        sfxVolume = volume;
    }
}
