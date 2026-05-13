package ru.vsu.model;
public class Course implements Identifiable {
    private String id;
    private String title;
    private int hours;

    public Course() {
    }

    public Course(String id, String title, int hours) {
        this.id = id;
        this.title = title;
        this.hours = hours;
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

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        this.hours = hours;
    }

    @Override
    public String toString() {
        return String.format("[ID: %s] %s (%d ч.)", id, title, hours);
    }

    public static class Builder {
        private String id;
        private String title;
        private int hours;

        public Builder id(String id) {
            this.id = id;
            return this;
        }

        public Builder title(String title) {
            this.title = title;
            return this;
        }

        public Builder hours(int hours) {
            this.hours = hours;
            return this;
        }

        public Course build() {
            return new Course(id, title, hours);
        }
    }
}
