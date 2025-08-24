package homeworkLMS;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        //todo Homework LMS✅
        /// EducationCenter деген абстракт класс тузунуз. Полелери: name, locatedCountry, LocalDate foundationYear;
        /// Абстракт класска School , University, College деген саб класстарды тузунуз.
        /// Study деген интерфейс тузуп, ичине void getStudentsEducationCenter(), void getStudentsStudyingYear()  деген 2 метод тузунуз.
        /// Student деген класс тузунуз. Полелери: name, surname, Gender gender,  LocalDate dateOfStart()(студент кайсыл жылы окуп баштаганы), EducationCenter educationCenter;
        /// Main класста студенттердин массивин тузуп ичине 10 студент салыныз. Студенттер ар кандай окуу жайда окусун.
        /// Main класста 1 метод тузунуз.
        /// 1 - метод бардык студенттер жонундо маалыматты, кайсыл студент кайсы окуу жайда окуганы тууралу маалыматты жана окуганыны канча жыл болгону тууралу маалыматты чыгарып берсин.

        EducationCenter school = new School("School #1","KGZ", LocalDate.of(1980,3,1));
        EducationCenter university = new University("Manas University","KGZ", LocalDate.of(1986,2,21));
        EducationCenter college = new College("Medical College","KZ", LocalDate.of(2000,7,11));

        Student[] students = {
                new Student("Aibek","Usenov","male",LocalDate.of(2020,9,1), school),
                new Student("Aigul","Kalysova","female",LocalDate.of(2023,9,1), university),
                new Student("Saykal","Urmatova","female",LocalDate.of(2022,9,1), college),
                new Student("Rayana","Alymova","female",LocalDate.of(2021,9,1), university),
                new Student("Tunuk","Akylbekova","female",LocalDate.of(2019,9,1), school),
                new Student("Mirbek","Mamytov","male",LocalDate.of(2020,9,1), college),
                new Student("Kuba","Azimzhanov","male",LocalDate.of(2024,9,1), university),
                new Student("Sultan","Karimov","male",LocalDate.of(2022,9,1), college),
                new Student("Bek","Kukev","male",LocalDate.of(2018,9,1), school),
        };

        printStudentsInfo(students);

    }

    public static void printStudentsInfo(Student[] students){
        for (Student s : students){
            System.out.println("Student: " + s);
            s.getStudentsEducationCenter();
            s.getStudentsStudyingYear();
            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        }
    }

}
