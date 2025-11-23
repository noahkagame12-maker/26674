package Kagame_Noah_26674.q2;

import com.school.management.Fee;
import com.school.management.SchoolDataException;

//StudentRecord Class (Final)
final class StudentRecord extends Fee {
public StudentRecord(int id, String createdDate, String updatedDate, String schoolName,
                   String address, String phoneNumber, String email, String departmentName,
                   String departmentCode, String teacherName, String subject,
                   String teacherEmail, String phone, String studentName, int rollNumber,
                   String grade, String contactNumber, String courseName, String courseCode,
                   double creditHours, String examName, double maxMarks, String examDate,
                   double obtainedMarks, String remarks, double tuitionFee, double examFee) throws SchoolDataException {
   super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email,
         departmentName, departmentCode, teacherName, subject, teacherEmail,
         phone, studentName, rollNumber, grade, contactNumber, courseName,
         courseCode, creditHours, examName, maxMarks, examDate, obtainedMarks, remarks,
         tuitionFee, examFee);
}

public double calculateAverageMarks() {
   return (getObtainedMarks() / getMaxMarks()) * 100;
}

public void displayAllDetails() {
   System.out.println("26674 \n=== SCHOOL MANAGEMENT SYSTEM - ALL DETAILS ===");
   System.out.println("26674 School: " + getSchoolName());
   System.out.println("26674 Department: " + getDepartmentName() + " (" + getDepartmentCode() + ")");
   System.out.println("26674 Teacher: " + getTeacherName() + " - " + getSubject());
   System.out.println("26674 Student: " + getStudentName() + ", Roll No: " + getRollNumber() + ", Grade: " + getGrade());
   System.out.println("26674 Course: " + getCourseName() + " (" + getCourseCode() + ")");
   System.out.println("26674 Exam: " + getExamName() + " - " + getExamDate());
   System.out.println("26674 Marks: " + getObtainedMarks() + "/" + getMaxMarks());
   System.out.println("26674 Remarks: " + getRemarks());
   System.out.println("26674 Average: " + String.format("%.2f", calculateAverageMarks()) + "%");
   System.out.println("26674 Tuition Fee: $" + getTuitionFee());
   System.out.println("26674 Exam Fee: $" + getExamFee());
   System.out.println("26674 Total Fee: $" + getTotalFee());
   System.out.println("26674 =============================================");
}
}
