package org.example.annotation;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component("classicalMusicBean")
@Scope("singleton")
public class ClassicalMusic implements Music {
    List<String> songs = new ArrayList<>();

    {
        songs.add("Hungarian Rhapsody");
        songs.add("Symphony no. 5 in C Minor, op. 67");
        songs.add("Night on Bald Mountain");
    }

    @PostConstrauct
    public void doInit() {
        System.out.println("Init");
    }

    @PreDestroy
    public void doDestroy() {
        System.out.println("Destroy");
    }

    @Override
    public List<String> getSong() {
        return songs;
    }
}