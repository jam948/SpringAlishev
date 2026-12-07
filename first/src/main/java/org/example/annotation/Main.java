package org.example.annotation;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext(
                "applicationContext1.xml"
        );

//        Music classicalMusicBean = context.getBean("classicalMusicBean", Music.class);
//
//        System.out.println(classicalMusicBean.getSong());
//
//        Music rockMusicBean = context.getBean("rockMusicBean", Music.class);
//
//        System.out.println(rockMusicBean.getSong());

//        MusicPlayer player = context.getBean("musicPlayer", MusicPlayer.class);


        MusicPlayer player = context.getBean("musicPlayer", MusicPlayer.class);
//        player.playMusic(Genres.CLASSICAL);

        System.out.println(player.getName());
    }
}
