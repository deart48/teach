package ru.vsu.service;

import ru.vsu.factory.CourseFactory;
import ru.vsu.factory.DefaultCourseFactory;
import ru.vsu.factory.DefaultTeacherFactory;
import ru.vsu.factory.TeacherFactory;
import ru.vsu.model.Course;
import ru.vsu.model.Teacher;
import ru.vsu.repository.CourseRepository;
import ru.vsu.repository.TeacherRepository;

import java.util.List;

public class EducationService {
    private final TeacherRepository teacherRepo;
    private final CourseRepository courseRepo;
    private final TeacherFactory teacherFactory;
    private final CourseFactory courseFactory;

    public EducationService(TeacherRepository teacherRepo, CourseRepository courseRepo) {
        this(teacherRepo, courseRepo, new DefaultTeacherFactory(), new DefaultCourseFactory());
    }

    public EducationService(
            TeacherRepository teacherRepo,
            CourseRepository courseRepo,
            TeacherFactory teacherFactory,
            CourseFactory courseFactory
    ) {
        this.teacherRepo = teacherRepo;
        this.courseRepo = courseRepo;
        this.teacherFactory = teacherFactory;
        this.courseFactory = courseFactory;
    }

    public void addTeacher(String name, int age) {
        teacherRepo.save(teacherFactory.create(name, age));
    }

    public void addCourse(String title, int hours) {
        courseRepo.save(courseFactory.create(title, hours));
    }

    public void assignCourseToTeacher(String teacherId, String courseId) {
        Teacher teacher = teacherRepo.findById(teacherId).orElseThrow(() -> new RuntimeException("Преподаватель не найден"));
        Course course = courseRepo.findById(courseId).orElseThrow(() -> new RuntimeException("Курс не найден"));
        if (teacher.getCourses().stream().noneMatch(c -> c.getId().equals(course.getId()))) {
            teacher.getCourses().add(course);
            teacherRepo.save(teacher);
        }
    }

    public void removeCourseFromTeacher(String teacherId, String courseId) {
        Teacher teacher = teacherRepo.findById(teacherId).orElseThrow(() -> new RuntimeException("Преподаватель не найден"));
        if (teacher.getCourses().removeIf(course -> course.getId().equals(courseId))) {
            teacherRepo.save(teacher);
        }
    }

    public void updateTeacher(String id, String newName, Integer newAge) {
        Teacher teacher = teacherRepo.findById(id).orElseThrow(() -> new RuntimeException("Преподаватель не найден"));
        if (newName != null && !newName.isBlank()) teacher.setName(newName);
        if (newAge != null) teacher.setAge(newAge);
        teacherRepo.save(teacher);
    }

    public void updateCourse(String id, String newTitle, Integer newHours) {
        Course course = courseRepo.findById(id).orElseThrow(() -> new RuntimeException("Курс не найден"));
        if (newTitle != null && !newTitle.isBlank()) course.setTitle(newTitle);
        if (newHours != null) course.setHours(newHours);
        courseRepo.save(course);
    }

    public void deleteTeacher(String id) {
        teacherRepo.deleteById(id);
    }

    public void deleteCourse(String id) {
        courseRepo.deleteById(id);
        teacherRepo.findAll().forEach(t -> t.getCourses().removeIf(course -> course.getId().equals(id)));
    }

    public List<Teacher> getAllTeachers() {
        return teacherRepo.findAll();
    }

    public List<Course> getAllCourses() {
        return courseRepo.findAll();
    }
}
