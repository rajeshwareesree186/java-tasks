package training;

import java.math.BigDecimal;

public class Enrollment {
    private int enrollmentId;
    private int studentId;
    private int courseId;
    private BigDecimal amountPaid;
    private String status;

    public Enrollment(int enrollmentId, int studentId, int courseId,
                      BigDecimal amountPaid, String status) {
        this.enrollmentId = enrollmentId;
        this.studentId = studentId;
        this.courseId = courseId;
        this.amountPaid = amountPaid;
        this.status = status;
    }

    public int getEnrollmentId() { return enrollmentId; }
    public int getStudentId() { return studentId; }
    public int getCourseId() { return courseId; }
    public BigDecimal getAmountPaid() { return amountPaid; }
    public String getStatus() { return status; }
}
