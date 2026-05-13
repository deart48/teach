package ru.vsu;

import ru.vsu.factory.EducationApplicationFactory;

public class Main {
    public static void main(String[] args) {
        new EducationApplicationFactory().createConsoleUi().start();
    }
}
