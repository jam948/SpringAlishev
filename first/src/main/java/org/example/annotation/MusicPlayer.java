package org.example.annotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class MusicPlayer {
    @Value("${musicPlayer.name}")
    private String name;
    @Value("${musicPlayer.volume}")
    private int volume;

    @Autowired
    @Qualifier("rockMusicBean")
    private Music rockMusic;
    @Autowired
    @Qualifier("classicalMusicBean")
    private Music classicalMusic;

    public void playMusic(Genres genre) {
        switch (genre) {
            case ROCK -> {
                for (String music : rockMusic.getSong()) {
                    System.out.println(music);
                }
            }
            case CLASSICAL -> {
                for (String music : classicalMusic.getSong()) {
                    System.out.println(music);
                }
            }
        }
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }
}

enum Genres {
    CLASSICAL,
    ROCK
}
