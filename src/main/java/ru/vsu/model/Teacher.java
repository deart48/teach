package ru.vsu.model;
import java.util.ArrayList;
import java.util.List;
public class Teacher implements Identifiable {
    private String id;
    private String name;
    private int age;

    private List<Course> courses = new ArrayList<>();

    public Teacher() {
    }

    public Teacher(String id, String name, int age, List<Course> courses) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.courses = courses != null ? courses : new ArrayList<>();
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses != null ? courses : new ArrayList<>();
    }

    @Override
    public String toString() {
        return String.format("[ID: %s] %s (%d лет)", id, name, age);
    }

    public static class Builder {
        private String id;
        private String name;
        private int age;
        private List<Course> courses = new ArrayList<>();

        public Builder id(String id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder age(int age) {
            this.age = age;
            return this;
        }

        public Builder courses(List<Course> courses) {
            this.courses = courses != null ? courses : new ArrayList<>();
            return this;
        }

        public Teacher build() {
            return new Teacher(id, name, age, courses);
        }
    }
}
