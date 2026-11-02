package liveCoding.reflections;

import liveCoding.Annotation.Benchmark;
import liveCoding.Annotation.Description;
import liveCoding.Annotation.NotNull;

public class Student {
    @NotNull
    private String name;
    private String surName;
    private String faculty;
    private int age;

    public Student(int age, String faculty, String name, String surName) {
        this.age = age;
        this.faculty = faculty;
        this.name = name;
        this.surName = surName;
    }
    @Benchmark
    public int getAge() {
        return age;
    }

    public String getFaculty() {
        return faculty;
    }

    @AnnotationDemo
    public String getName() {
        return name;
    }
    @Description("Тестовая аннотация")
    public String getSurName() {
        return surName;
    }

    @Override
    public String toString() {
        return "Student{" +
                "age=" + age +
                ", name='" + name + '\'' +
                ", surName='" + surName + '\'' +
                ", faculty='" + faculty + '\'' +
                '}';
    }
}
