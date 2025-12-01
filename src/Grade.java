public class Grade {
    private Student student;
    private Course course;
    private int score;

    public Grade(Student student, Course course, int score) {
        this.student = student;
        this.course = course;
        setScore(score);
    }

    public Student getStudent() { return student; }
    public Course getCourse() { return course; }

    public int getScore() { return score; }
    public void setScore(int score) {
        if (score < 0 || score > 100) throw new IllegalArgumentException("Nilai angka harus 0-100");
        this.score = score;
    }

    public String getLetterGrade() {
        int s = score;
        if (s >= 90) return "A";
        if (s >= 85) return "A-";
        if (s >= 80) return "B+";
        if (s >= 75) return "B";
        if (s >= 70) return "B-";
        if (s >= 65) return "C+";
        if (s >= 60) return "C";
        if (s >= 50) return "D";
        return "E";
    }

    public double getPoint() {
        String grade = getLetterGrade();
        return switch (grade) {
            case "A" -> 4.0;
            case "A-" -> 3.7;
            case "B+" -> 3.3;
            case "B" -> 3.0;
            case "B-" -> 2.7;
            case "C+" -> 2.3;
            case "C" -> 2.0;
            case "D" -> 1.0;
            default -> 0.0;
        };
    }

    public String getStatus() {
        return (score >= 60) ? "LULUS " : "TIDAK LULUS";
    }
}
