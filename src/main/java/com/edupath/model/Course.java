package com.edupath.model;

public class Course {
    private String code;
    private String name;
    private String level;
    private double price;
    private String description;
    private String teacher;
    private int duration;
    private boolean isFull;
    private int studentCount;
    private String startDate;

    public Course() {}

    public Course(String code, String name, String level, double price,
                  String description, String teacher, int duration,
                  boolean isFull, int studentCount, String startDate) {
        this.code = code;
        this.name = name;
        this.level = level;
        this.price = price;
        this.description = description;
        this.teacher = teacher;
        this.duration = duration;
        this.isFull = isFull;
        this.studentCount = studentCount;
        this.startDate = startDate;
    }

    public Course(String code, String name, String level, String description, double price, String teacher, boolean isFull, int duration, int studentCount, String startDate) {
        this.code = code;
        this.name = name;
        this.level = level;
        this.description = description;
        this.price = price;
        this.teacher = teacher;
        this.isFull = isFull;
        this.duration = duration;
        this.studentCount = studentCount;
        this.startDate = startDate;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTeacher() {
        return teacher;
    }

    public void setTeacher(String teacher) {
        this.teacher = teacher;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public boolean isFull() {
        return isFull;
    }

    public void setFull(boolean full) {
        isFull = full;
    }

    public int getStudentCount() {
        return studentCount;
    }

    public void setStudentCount(int studentCount) {
        this.studentCount = studentCount;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }
}