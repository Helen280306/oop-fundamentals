import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        System.out.println("============================================");
        System.out.println("STUDENT GRADE MANAGEMENT SYSTEM");
        System.out.println("============================================\n");

        System.out.println("=== REGISTRASI MAHASISWA ===");
        List<Student> students = new ArrayList<>();
        students.add(new Student("John Doe", "Teknik Informatika", 2021));
        System.out.println("Mahasiswa berhasil ditambahkan: " + students.get(0).getStudentId() + " - " + students.get(0).getName());
        students.add(new Student("Jane Smith", "Sistem Informasi", 2022));
        System.out.println("Mahasiswa berhasil ditambahkan: " + students.get(1).getStudentId() + " - " + students.get(1).getName());
        students.add(new Student("Bob Wilson", "Teknik Informatika", 2020));
        System.out.println("Mahasiswa berhasil ditambahkan: " + students.get(2).getStudentId() + " - " + students.get(2).getName());

        System.out.println("\n=== REGISTRASI MATA KULIAH ===");
        List<Course> courses = new ArrayList<>();
        courses.add(new Course("CS101", "Pemrograman Dasar", 3, "Pak Budi"));
        System.out.println("Mata kuliah berhasil ditambahkan: " + courses.get(0).getCourseCode() + " - " + courses.get(0).getCourseName());
        courses.add(new Course("CS102", "Struktur Data", 4, "Bu Ani"));
        System.out.println("Mata kuliah berhasil ditambahkan: " + courses.get(1).getCourseCode() + " - " + courses.get(1).getCourseName());
        courses.add(new Course("MTK201", "Kalkulus II", 3, "Pak Joko"));
        System.out.println("Mata kuliah berhasil ditambahkan: " + courses.get(2).getCourseCode() + " - " + courses.get(2).getCourseName());
        courses.add(new Course("ENG101", "English for IT", 2, "Miss Linda"));
        System.out.println("Mata kuliah berhasil ditambahkan: " + courses.get(3).getCourseCode() + " - " + courses.get(3).getCourseName());

        System.out.println("\n=== INPUT NILAI ===");
        List<Grade> grades = new ArrayList<>();

        grades.add(new Grade(students.get(0), courses.get(0), 85));
        System.out.println("Nilai berhasil diinput: " + students.get(0).getName() + " - " + courses.get(0).getCourseName() + ": 85 (" + grades.get(0).getLetterGrade() + ")");

        grades.add(new Grade(students.get(0), courses.get(1), 78));
        System.out.println("Nilai berhasil diinput: " + students.get(0).getName() + " - " + courses.get(1).getCourseName() + ": 78 (" + grades.get(1).getLetterGrade() + ")");

        grades.add(new Grade(students.get(1), courses.get(0), 92));
        System.out.println("Nilai berhasil diinput: " + students.get(1).getName() + " - " + courses.get(0).getCourseName() + ": 92 (" + grades.get(2).getLetterGrade() + ")");

        grades.add(new Grade(students.get(1), courses.get(3), 88));
        System.out.println("Nilai berhasil diinput: " + students.get(1).getName() + " - " + courses.get(3).getCourseName() + ": 88 (" + grades.get(3).getLetterGrade() + ")");

        grades.add(new Grade(students.get(2), courses.get(2), 65));
        System.out.println("Nilai berhasil diinput: " + students.get(2).getName() + " - " + courses.get(2).getCourseName() + ": 65 (" + grades.get(4).getLetterGrade() + ")");

        grades.add(new Grade(students.get(2), courses.get(0), 70));
        System.out.println("Nilai berhasil diinput: " + students.get(2).getName() + " - " + courses.get(0).getCourseName() + ": 70 (" + grades.get(5).getLetterGrade() + ")");

        for (Student s : students) {
            double totalPoints = 0;
            int count = 0;
            for (Grade g : grades) {
                if (g.getStudent() == s) {
                    totalPoints += g.getPoint();
                    count++;
                }
            }
            if (count > 0) s.setGpa(totalPoints / count);
        }

        System.out.println("\n============================================");
        System.out.println("DAFTAR MAHASISWA");
        System.out.println("============================================");
        for (Student s : students) {
            System.out.println("[" + s.getStudentId() + "] " + s.getName());
            System.out.println("Jurusan       : " + s.getMajor());
            System.out.println("Tahun Masuk   : " + s.getEnrollmentYear());
            System.out.println("GPA           : " + String.format("%.2f", s.getGpa()));
            System.out.println("Status        : " + s.getStudentStatus());
            System.out.println("Lama Kuliah   : " + s.getStudyDuration() + " tahun");
            System.out.println("--------------------------------------------");
        }
        System.out.println("Total Mahasiswa: " + Student.getTotalStudents());

        System.out.println("\n============================================");
        System.out.println("DAFTAR MATA KULIAH");
        System.out.println("============================================");
        for (Course c : courses) {
            c.displayCourseInfo();
        }
        System.out.println("Total Mata Kuliah: " + Course.getTotalCourses());

        System.out.println("\n============================================");
        System.out.println("DAFTAR NILAI MAHASISWA");
        System.out.println("============================================");
        for (Grade g : grades) {
            System.out.println("Mahasiswa : " + g.getStudent().getName() + " (" + g.getStudent().getStudentId() + ")");
            System.out.println("Mata Kuliah : " + g.getCourse().getCourseName() + " (" + g.getCourse().getCourseCode() + ")");
            System.out.println("Nilai : " + g.getScore() + " | Grade: " + g.getLetterGrade() + " | Point: " + g.getPoint() + " | Status: " + g.getStatus());
            System.out.println("--------------------------------------------");
        }

        System.out.println("\n============================================");
        System.out.println("STATISTIK SISTEM");
        System.out.println("============================================");

        Student topStudent = students.get(0);
        for (Student s : students) {
            if (s.getGpa() > topStudent.getGpa()) topStudent = s;
        }
        System.out.println("Mahasiswa dengan GPA Tertinggi: " + topStudent.getName() + " (" + String.format("%.2f", topStudent.getGpa()) + ")");
        System.out.println("Total Mahasiswa Terdaftar: " + Student.getTotalStudents());
        System.out.println("Total Mata Kuliah Tersedia: " + Course.getTotalCourses());
        System.out.println("============================================");
    }
}
