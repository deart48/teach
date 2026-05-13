package ru.vsu.model;

import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Teacher {
    private String id;
    private String name;
    private int age;
    
    @Builder.Default
    private List<Course> courses = new ArrayList<>();

    @Override
    public String toString() {
        return String.format("[ID: %s] %s (%d лет)", id, name, age);
    }
}
