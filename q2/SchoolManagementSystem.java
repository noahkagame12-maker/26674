package Kagame_Noah_26674.q2;

//Main Class
import java.util.Scanner;

public class SchoolManagementSystem {
public static void main(String[] args) {
   Scanner scanner = new Scanner(System.in);
   
   try {
       System.out.println("26674 === SCHOOL MANAGEMENT SYSTEM ===");
       
       // Input data
       System.out.print("26674 Enter School Name: ");
       String schoolName = scanner.nextLine();
       
       System.out.print("26674 Enter School Address: ");
       String address = scanner.nextLine();
       
       System.out.print("26674 Enter School Phone (10 digits): ");
       String phoneNumber = scanner.nextLine();
       
       System.out.print("26674 Enter School Email: ");
       String email = scanner.nextLine();
       
       System.out.print("26674 Enter Department Name: ");
       String departmentName = scanner.nextLine();
       
       System.out.print("26674 Enter Department Code: ");
       String departmentCode = scanner.nextLine();
       
       System.out.print("26674 Enter Teacher Name: ");
       String teacherName = scanner.nextLine();
       
       System.out.print("26674 Enter Subject: ");
       String subject = scanner.nextLine();
       
       System.out.print("26674 Enter Teacher Email: ");
       String teacherEmail = scanner.nextLine();
       
       System.out.print("26674 Enter Teacher Phone: ");
       String teacherPhone = scanner.nextLine();
       
       System.out.print("26674 Enter Student Name: ");
       String studentName = scanner.nextLine();
       
       System.out.print("26674 Enter Roll Number: ");
       int rollNumber = scanner.nextInt();
       scanner.nextLine();
       
       System.out.print("26674 Enter Grade: ");
       String grade = scanner.nextLine();
       
       System.out.print("26674 Enter Contact Number: ");
       String contactNumber = scanner.nextLine();
       
       System.out.print("26674 Enter Course Name: ");
       String courseName = scanner.nextLine();
       
       System.out.print("26674 Enter Course Code: ");
       String courseCode = scanner.nextLine();
       
       System.out.print("26674 Enter Credit Hours: ");
       double creditHours = scanner.nextDouble();
       
       scanner.nextLine();
       System.out.print("26674 Enter Exam Name: ");
       String examName = scanner.nextLine();
       
       System.out.print("26674 Enter Maximum Marks: ");
       double maxMarks = scanner.nextDouble();
       
       scanner.nextLine();
       System.out.print("26674 Enter Exam Date: ");
       String examDate = scanner.nextLine();
       
       System.out.print("26674 Enter Obtained Marks: ");
       double obtainedMarks = scanner.nextDouble();
       
       scanner.nextLine();
       System.out.print("26674 Enter Remarks: ");
       String remarks = scanner.nextLine();
       
       System.out.print("26674 Enter Tuition Fee: ");
       double tuitionFee = scanner.nextDouble();
       
       System.out.print("26674 Enter Exam Fee: ");
       double examFee = scanner.nextDouble();
       
       // Create StudentRecord object
       StudentRecord record = new StudentRecord(
           1, "2024-01-01", "2024-01-15", schoolName, address, phoneNumber, email,
           departmentName, departmentCode, teacherName, subject, teacherEmail,
           teacherPhone, studentName, rollNumber, grade, contactNumber, courseName,
           courseCode, creditHours, examName, maxMarks, examDate, obtainedMarks,
           remarks, tuitionFee, examFee
       );
       
       // Display all details
       record.displayAllDetails();
       
   } catch (SchoolDataException e) {
       System.out.println("26674 Error: " + e.getMessage());
   } catch (Exception e) {
       System.out.println("26674 Unexpected error: " + e.getMessage());
   } finally {
       scanner.close();
   }
}
}
