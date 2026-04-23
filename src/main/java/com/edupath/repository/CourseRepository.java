package com.edupath.repository;

import com.edupath.model.Course;

import java.util.*;

public class CourseRepository {

    public static List<Course> getAll() {
        List<Course> list = new ArrayList<>();

        list.add(new Course("IELTS-6.5", "IELTS 6.5", "Intermediate", 5000000,
                "Lộ trình IELTS", "Mr A", 3, false, 10, "2026-06-01"));

        list.add(new Course("BASIC-01", "English Basic", "Beginner", 2000000,
                "Cơ bản", "Ms B", 2, false, 0, "2026-05-01"));

        list.add(new Course("ADV-01", "Advanced English", "Advanced", 7000000,
                "Nâng cao", "Mr C", 4, true, 20, "2026-07-01"));

        return list;
    }
}