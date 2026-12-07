package org.example.first;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestSpring {
    public static void main(String[] args) {
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext(
                "applicationContext.xml"
        );

        Music music1 = context.getBean("music", Music.class);
        Music music2 = context.getBean("music", Music.class);

        System.out.println(music1.equals(music2));

        MusicPlayer player = context.getBean("musicPlayer", MusicPlayer.class);
        context.close();
    }
}
