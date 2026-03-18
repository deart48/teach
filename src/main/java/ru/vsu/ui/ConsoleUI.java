package ru.vsu.ui;

import ru.vsu.model.Teacher;
import ru.vsu.service.EducationService;

import java.util.Scanner;

public class ConsoleUI {
    private final EducationService service;
    private final Scanner scanner;

    public ConsoleUI(EducationService service) {
        this.service = service;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        while (true) {
            System.out.println("\n--- Система управления образованием ---");
            System.out.println("1. Преподаватели (Добавить / Редактировать / Удалить / Список)");
            System.out.println("2. Курсы (Добавить / Редактировать / Удалить / Список)");
            System.out.println("3. Связки (Назначить курс преподавателю / Удалить курс)");
            System.out.println("4. Отчеты (Преподаватели отдельно / Курсы отдельно / Все вместе)");
            System.out.println("0. Выход");
            System.out.print("Выберите пункт: ");

            String choice = scanner.nextLine();
            try {
                switch (choice) {
                    case "1" -> manageTeachers();
                    case "2" -> manageCourses();
                    case "3" -> manageLinks();
                    case "4" -> manageReports();
                    case "0" -> { return; }
                    default -> System.out.println("Неверный выбор.");
                }
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private void manageTeachers() {
        System.out.println("\n1. Добавить 2. Редактировать 3. Удалить 4. Список");
        switch (scanner.nextLine()) {
            case "1" -> {
                System.out.print("Имя: "); String name = scanner.nextLine();
                System.out.print("Возраст: "); int age = Integer.parseInt(scanner.nextLine());
                service.addTeacher(name, age);
            }
            case "2" -> {
                System.out.print("ID: "); String id = scanner.nextLine();
                System.out.print("Новое имя (оставьте пустым для пропуска): "); String name = scanner.nextLine();
                System.out.print("Новый возраст (0 для пропуска): "); int age = Integer.parseInt(scanner.nextLine());
                service.updateTeacher(id, name, age == 0 ? null : age);
            }
            case "3" -> {
                System.out.print("ID: "); service.deleteTeacher(scanner.nextLine());
            }
            case "4" -> service.getAllTeachers().forEach(System.out::println);
        }
    }

    private void manageCourses() {
        System.out.println("\n1. Добавить 2. Редактировать 3. Удалить 4. Список");
        switch (scanner.nextLine()) {
            case "1" -> {
                System.out.print("Название: "); String title = scanner.nextLine();
                System.out.print("Часы: "); int hours = Integer.parseInt(scanner.nextLine());
                service.addCourse(title, hours);
            }
            case "2" -> {
                System.out.print("ID: "); String id = scanner.nextLine();
                System.out.print("Новое название (пусто для пропуска): "); String title = scanner.nextLine();
                System.out.print("Новые часы (0 для пропуска): "); int hours = Integer.parseInt(scanner.nextLine());
                service.updateCourse(id, title, hours == 0 ? null : hours);
            }
            case "3" -> {
                System.out.print("ID: "); service.deleteCourse(scanner.nextLine());
            }
            case "4" -> service.getAllCourses().forEach(System.out::println);
        }
    }

    private void manageLinks() {
        System.out.println("\n1. Назначить курс преподавателю 2. Удалить курс у преподавателя");
        switch (scanner.nextLine()) {
            case "1" -> {
                System.out.print("ID Преподавателя: "); String tId = scanner.nextLine();
                System.out.print("ID Курса: "); String cId = scanner.nextLine();
                service.assignCourseToTeacher(tId, cId);
            }
            case "2" -> {
                System.out.print("ID Преподавателя: "); String tId = scanner.nextLine();
                System.out.print("ID Курса: "); String cId = scanner.nextLine();
                service.removeCourseFromTeacher(tId, cId);
            }
        }
    }

    private void manageReports() {
        System.out.println("\n1. Список преподавателей 2. Список курсов 3. Полный отчет");
        switch (scanner.nextLine()) {
            case "1" -> service.getAllTeachers().forEach(System.out::println);
            case "2" -> service.getAllCourses().forEach(System.out::println);
            case "3" -> {
                for (Teacher t : service.getAllTeachers()) {
                    System.out.println(t);
                    if (t.getCourses().isEmpty()) {
                        System.out.println("  - Курсов нет");
                    } else {
                        t.getCourses().forEach(c -> System.out.println("  - " + c));
                    }
                }
            }
        }
    }
}