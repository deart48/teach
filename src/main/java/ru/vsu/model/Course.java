package ru.vsu.model;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Course {
    private String id;
    private String title;
    private int hours;

    @Override
    public String toString() {
        return String.format("[ID: %s] %s (%d ч.)", id, title, hours);
    }
}
