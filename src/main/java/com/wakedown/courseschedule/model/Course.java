package com.wakedown.courseschedule.model;

public class Course {
    private Long id;
    private String name;
    private String teacher;
    private String classroom;
    private String weekDay;
    private Integer startWeek;
    private Integer endWeek;
    private Integer startSection;
    private Integer endSection;
    private String color;
    private String notes;

    public Course() {
    }

    public Course(String name, String teacher, String classroom, String weekDay, 
                  Integer startWeek, Integer endWeek, Integer startSection, Integer endSection) {
        this.name = name;
        this.teacher = teacher;
        this.classroom = classroom;
        this.weekDay = weekDay;
        this.startWeek = startWeek;
        this.endWeek = endWeek;
        this.startSection = startSection;
        this.endSection = endSection;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getTeacher() { return teacher; }
    public void setTeacher(String teacher) { this.teacher = teacher; }
    public String getClassroom() { return classroom; }
    public void setClassroom(String classroom) { this.classroom = classroom; }
    public String getWeekDay() { return weekDay; }
    public void setWeekDay(String weekDay) { this.weekDay = weekDay; }
    public Integer getStartWeek() { return startWeek; }
    public void setStartWeek(Integer startWeek) { this.startWeek = startWeek; }
    public Integer getEndWeek() { return endWeek; }
    public void setEndWeek(Integer endWeek) { this.endWeek = endWeek; }
    public Integer getStartSection() { return startSection; }
    public void setStartSection(Integer startSection) { this.startSection = startSection; }
    public Integer getEndSection() { return endSection; }
    public void setEndSection(Integer endSection) { this.endSection = endSection; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    @Override
    public String toString() {
        return name + " (" + weekDay + " " + startSection + "-" + endSection + "节)";
    }
}
