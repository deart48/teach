package ru.vsu.ui;

import ru.vsu.model.Teacher;
import ru.vsu.service.EducationService;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class ConsoleUI {
    private final EducationService service;
    private final Scanner scanner;
    private final Map<String, Command> mainCommands;
    private final Map<String, Command> teacherCommands;
    private final Map<String, Command> courseCommands;
    private final Map<String, Command> linkCommands;
    private final Map<String, Command> reportCommands;
    private boolean running;

    public ConsoleUI(EducationService service) {
        this.service = service;
        this.scanner = new Scanner(System.in);
        this.mainCommands = createMainCommands();
        this.teacherCommands = createTeacherCommands();
        this.courseCommands = createCourseCommands();
        this.linkCommands = createLinkCommands();
        this.reportCommands = createReportCommands();
    }

    public void start() {
        running = true;
        while (running) {
            System.out.println("\n--- Система управления образованием ---");
            System.out.println("1. Преподаватели (Добавить / Редактировать / Удалить / Список)");
            System.out.println("2. Курсы (Добавить / Редактировать / Удалить / Список)");
            System.out.println("3. Связки (Назначить курс преподавателю / Удалить курс)");
            System.out.println("4. Отчеты (Преподаватели отдельно / Курсы отдельно / Все вместе)");
            System.out.println("0. Выход");
            System.out.print("Выберите пункт: ");

            try {
                if (!executeCommand(mainCommands, scanner.nextLine())) {
                    System.out.println("Неверный выбор.");
                }
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private void manageTeachers() {
        System.out.println("\n1. Добавить 2. Редактировать 3. Удалить 4. Список");
        if (!executeCommand(teacherCommands, scanner.nextLine())) {
            System.out.println("Неверный выбор.");
        }
    }

    private void manageCourses() {
        System.out.println("\n1. Добавить 2. Редактировать 3. Удалить 4. Список");
        if (!executeCommand(courseCommands, scanner.nextLine())) {
            System.out.println("Неверный выбор.");
        }
    }

    private void manageLinks() {
        System.out.println("\n1. Назначить курс преподавателю 2. Удалить курс у преподавателя");
        if (!executeCommand(linkCommands, scanner.nextLine())) {
            System.out.println("Неверный выбор.");
        }
    }

    private void manageReports() {
        System.out.println("\n1. Список преподавателей 2. Список курсов 3. Полный отчет");
        if (!executeCommand(reportCommands, scanner.nextLine())) {
            System.out.println("Неверный выбор.");
        }
    }

    private boolean executeCommand(Map<String, Command> commands, String choice) {
        Command command = commands.get(choice);
        if (command == null) {
            return false;
        }

        command.execute();
        return true;
    }

    private Map<String, Command> createMainCommands() {
        Map<String, Command> commands = new LinkedHashMap<>();
        commands.put("1", this::manageTeachers);
        commands.put("2", this::manageCourses);
        commands.put("3", this::manageLinks);
        commands.put("4", this::manageReports);
        commands.put("0", this::stop);
        return commands;
    }

    private void stop() {
        running = false;
    }

    private Map<String, Command> createTeacherCommands() {
        Map<String, Command> commands = new LinkedHashMap<>();
        commands.put("1", this::addTeacher);
        commands.put("2", this::updateTeacher);
        commands.put("3", this::deleteTeacher);
        commands.put("4", this::printTeachers);
        return commands;
    }

    private Map<String, Command> createCourseCommands() {
        Map<String, Command> commands = new LinkedHashMap<>();
        commands.put("1", this::addCourse);
        commands.put("2", this::updateCourse);
        commands.put("3", this::deleteCourse);
        commands.put("4", this::printCourses);
        return commands;
    }

    private Map<String, Command> createLinkCommands() {
        Map<String, Command> commands = new LinkedHashMap<>();
        commands.put("1", this::assignCourseToTeacher);
        commands.put("2", this::removeCourseFromTeacher);
        return commands;
    }

    private Map<String, Command> createReportCommands() {
        Map<String, Command> commands = new LinkedHashMap<>();
        commands.put("1", this::printTeachers);
        commands.put("2", this::printCourses);
        commands.put("3", this::printFullReport);
        return commands;
    }

    private void addTeacher() {
        System.out.print("Имя: ");
        String name = scanner.nextLine();
        System.out.print("Возраст: ");
        int age = Integer.parseInt(scanner.nextLine());
        service.addTeacher(name, age);
    }

    private void updateTeacher() {
        System.out.print("ID: ");
        String id = scanner.nextLine();
        System.out.print("Новое имя (оставьте пустым для пропуска): ");
        String name = scanner.nextLine();
        System.out.print("Новый возраст (0 для пропуска): ");
        int age = Integer.parseInt(scanner.nextLine());
        service.updateTeacher(id, name, age == 0 ? null : age);
    }

    private void deleteTeacher() {
        System.out.print("ID: ");
        service.deleteTeacher(scanner.nextLine());
    }

    private void printTeachers() {
        service.getAllTeachers().forEach(System.out::println);
    }

    private void addCourse() {
        System.out.print("Название: ");
        String title = scanner.nextLine();
        System.out.print("Часы: ");
        int hours = Integer.parseInt(scanner.nextLine());
        service.addCourse(title, hours);
    }

    private void updateCourse() {
        System.out.print("ID: ");
        String id = scanner.nextLine();
        System.out.print("Новое название (пусто для пропуска): ");
        String title = scanner.nextLine();
        System.out.print("Новые часы (0 для пропуска): ");
        int hours = Integer.parseInt(scanner.nextLine());
        service.updateCourse(id, title, hours == 0 ? null : hours);
    }

    private void deleteCourse() {
        System.out.print("ID: ");
        service.deleteCourse(scanner.nextLine());
    }

    private void printCourses() {
        service.getAllCourses().forEach(System.out::println);
    }

    private void assignCourseToTeacher() {
        System.out.print("ID Преподавателя: ");
        String teacherId = scanner.nextLine();
        System.out.print("ID Курса: ");
        String courseId = scanner.nextLine();
        service.assignCourseToTeacher(teacherId, courseId);
    }

    private void removeCourseFromTeacher() {
        System.out.print("ID Преподавателя: ");
        String teacherId = scanner.nextLine();
        System.out.print("ID Курса: ");
        String courseId = scanner.nextLine();
        service.removeCourseFromTeacher(teacherId, courseId);
    }

    private void printFullReport() {
        for (Teacher teacher : service.getAllTeachers()) {
            System.out.println(teacher);
            if (teacher.getCourses().isEmpty()) {
                System.out.println("  - Курсов нет");
            } else {
                teacher.getCourses().forEach(course -> System.out.println("  - " + course));
            }
        }
    }

    @FunctionalInterface
    private interface Command {
        void execute();
    }
}