package ru.vsu;

import ru.vsu.repository.InMemoryCourseRepository;
import ru.vsu.repository.InMemoryTeacherRepository;
import ru.vsu.service.EducationService;
import ru.vsu.ui.ConsoleUI;

public class Main {
    public static void main(String[] args) {
        var teacherRepo = new InMemoryTeacherRepository();
        var courseRepo = new InMemoryCourseRepository();
        var service = new EducationService(teacherRepo, courseRepo);
        
        new ConsoleUI(service).start();
    }
}
