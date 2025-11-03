package com.example.btaprecycleview;

public class Subject {
    private String name;
    private String teacher;
    private String schedule;
    private String time;
    private String icon;

    public Subject(String name, String teacher, String schedule, String time, String icon) {
        this.name = name;
        this.teacher = teacher;
        this.schedule = schedule;
        this.time = time;
        this.icon = icon;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTeacher() {
        return teacher;
    }

    public void setTeacher(String teacher) {
        this.teacher = teacher;
    }

    public String getSchedule() {
        return schedule;
    }

    public void setSchedule(String schedule) {
        this.schedule = schedule;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }
}
