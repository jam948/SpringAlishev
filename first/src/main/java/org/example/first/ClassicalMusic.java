package org.example.first;

public class ClassicalMusic implements Music {
    private ClassicalMusic() {}

    public static ClassicalMusic getClassicalMusic() {
        return new ClassicalMusic();
    }

    @Override
    public String getSong() {
        return "Hungarian Phapsody";
    }

    public void doInit() {
        System.out.println("Init");
    }

    public void doDestroy() {
        System.out.println("Destroy");
    }
}
