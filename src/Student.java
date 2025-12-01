import java.time.Year;

public class Student {
    private String studentId;
    private String name;
    private String major;
    private int enrollmentYear;
    private double gpa;

    private static int totalStudents = 0;

    public Student(String name, String major, int enrollmentYear) {
        totalStudents++;
        this.studentId = String.format("STD%03d", totalStudents);
        setName(name);
        setMajor(major);
        setEnrollmentYear(enrollmentYear);
        this.gpa = 0.0;
    }

    public String getStudentId() { return studentId; }
    public String getName() { return name; }
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Nama tidak boleh kosong");
        this.name = name;
    }

    public String getMajor() { return major; }
    public void setMajor(String major) {
        if (major == null || major.trim().isEmpty()) throw new IllegalArgumentException("Jurusan tidak boleh kosong");
        this.major = major;
    }

    public int getEnrollmentYear() { return enrollmentYear; }
    public void setEnrollmentYear(int enrollmentYear) {
        if (enrollmentYear < 2015 || enrollmentYear > 2025) throw new IllegalArgumentException("Tahun masuk harus dari thn 2015-2025!");
        this.enrollmentYear = enrollmentYear;
    }

    public double getGpa() { return gpa; }
    public void setGpa(double gpa) {
        if (gpa < 0.0 || gpa > 4.0) throw new IllegalArgumentException("GPA must be 0.0-4.0");
        this.gpa = gpa;
    }

    public String getStudentStatus() {
        if (gpa >= 3.5) return "Cumlaude";
        if (gpa >= 3.0) return "Sangat Memuaskan";
        if (gpa >= 2.5) return "Memuaskan";
        return "Perlu Peningkatan";
    }

    public int getStudyDuration() {
        int currentYear = Year.now().getValue();
        return currentYear - enrollmentYear;
    }

    public static int getTotalStudents() {
        return totalStudents;
    }
}
