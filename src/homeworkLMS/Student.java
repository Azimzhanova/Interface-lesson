package homeworkLMS;

import java.time.LocalDate;
import java.time.Period;

public class Student implements Study{
    private String name;
    private String surname;
    private String gender;
    private LocalDate yearOfStart;
    private EducationCenter educationCenter;

    public Student(String name, String surname, String gender, LocalDate yearOfStart, EducationCenter educationCenter) {
        this.name = name;
        this.surname = surname;
        this.gender = gender;
        this.yearOfStart = yearOfStart;
        this.educationCenter = educationCenter;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public LocalDate getYearOfStart() {
        return yearOfStart;
    }

    public void setYearOfStudent(LocalDate yearOfStart) {
        this.yearOfStart = yearOfStart;
    }

    public EducationCenter getEducationCenter() {
        return educationCenter;
    }

    public void setEducationCenter(EducationCenter educationCenter) {
        this.educationCenter = educationCenter;
    }

    @Override
    public void getStudentsEducationCenter() {
        System.out.println(name + " " + surname + " uchitcya v " + educationCenter.getName());
    }

    @Override
    public void getStudentsStudyingYear() {
        int years = Period.between(yearOfStart,LocalDate.now()).getYears();
        System.out.println(name + " " + surname + " uchitsya uje " + years + " let");
    }

    @Override
    public String toString() {
        return name + " " + surname + " (" + gender + ")";

    }
}
