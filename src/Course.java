public class Course {
    private String courseCode;
    private String courseName;
    private int credits;
    private String lecturer;

    private static int totalCourses = 0;

    public Course(String courseCode, String courseName, int credits, String lecturer) {
        setCourseCode(courseCode);
        setCourseName(courseName);
        setCredits(credits);
        setLecturer(lecturer);
        totalCourses++;
    }
    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) {
        if (courseCode == null || courseCode.trim().isEmpty()) throw new IllegalArgumentException("Kode Mata Kuliah tidak boleh kosong");
        this.courseCode = courseCode.trim().toUpperCase();
    }

    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) {
        if (courseName == null || courseName.trim().isEmpty()) throw new IllegalArgumentException("Nama mata kuliah tidak boleh kosong");
        this.courseName = courseName;
    }

    public int getCredits() { return credits; }
    public void setCredits(int credits) {
        if (credits < 1 || credits > 4) throw new IllegalArgumentException("SKS harus 1-4!");
        this.credits = credits;
    }

    public String getLecturer() { return lecturer; }
    public void setLecturer(String lecturer) {
        if (lecturer == null || lecturer.trim().isEmpty()) throw new IllegalArgumentException("Nama Dosen tidak boleh kosong");
        this.lecturer = lecturer;
    }

    public boolean isHeavyCourse() { return credits >= 3; }
    public static int getTotalCourses() { return totalCourses; }

    public void displayCourseInfo() {
        System.out.print("[" + courseCode + "] " + courseName + " (" + credits + " SKS) - " + lecturer);
        if (isHeavyCourse()) System.out.print("**HEAVY COURSE**");
        System.out.println();
    }
}
