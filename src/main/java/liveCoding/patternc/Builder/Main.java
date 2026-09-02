package liveCoding.patternc.Builder;

public class Main {
    static void main() {
        Student student = new Student.StudentBuilder()
                .firstName("Вася")
                .lastName("Пупкин")
                .email("reklowwolker@gmail.com")
                .phoneNumber("01234")
                .build();

        System.out.println(student);
    }
}
