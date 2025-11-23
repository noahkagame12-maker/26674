package Kagame_Noah_26674.q1;

//Main Class
import java.util.Scanner;

public class HospitalManagementSystem {
public static void main(String[] args) {
   Scanner scanner = new Scanner(System.in);
   
   try {
       System.out.println("26674 === HOSPITAL MANAGEMENT SYSTEM ===");
       
       // Input data
       System.out.print("26674 Enter Hospital Name: ");
       String hospitalName = scanner.nextLine();
       
       System.out.print("26674 Enter Hospital Address: ");
       String address = scanner.nextLine();
       
       System.out.print("26674 Enter Hospital Phone (10 digits): ");
       String phoneNumber = scanner.nextLine();
       
       System.out.print("26674 Enter Hospital Email: ");
       String email = scanner.nextLine();
       
       System.out.print("26674 Enter Department Name: ");
       String departmentName = scanner.nextLine();
       
       System.out.print("26674 Enter Department Code: ");
       String departmentCode = scanner.nextLine();
       
       System.out.print("26674 Enter Doctor Name: ");
       String doctorName = scanner.nextLine();
       
       System.out.print("26674 Enter Specialization: ");
       String specialization = scanner.nextLine();
       
       System.out.print("26674 Enter Doctor Email: ");
       String doctorEmail = scanner.nextLine();
       
       System.out.print("26674 Enter Doctor Phone: ");
       String doctorPhone = scanner.nextLine();
       
       System.out.print("26674 Enter Nurse Name: ");
       String nurseName = scanner.nextLine();
       
       System.out.print("26674 Enter Shift (Day/Night): ");
       String shift = scanner.nextLine();
       
       System.out.print("26674 Enter Years of Experience: ");
       int experience = scanner.nextInt();
       scanner.nextLine(); // consume newline
       
       System.out.print("26674 Enter Patient Name: ");
       String patientName = scanner.nextLine();
       
       System.out.print("26674 Enter Patient Age: ");
       int age = scanner.nextInt();
       scanner.nextLine();
       
       System.out.print("26674 Enter Gender (Male/Female/Other): ");
       String gender = scanner.nextLine();
       
       System.out.print("26674 Enter Contact Number: ");
       String contactNumber = scanner.nextLine();
       
       System.out.print("26674 Enter Admission Date: ");
       String admissionDate = scanner.nextLine();
       
       System.out.print("26674 Enter Room Number: ");
       String roomNumber = scanner.nextLine();
       
       System.out.print("26674 Enter Room Charges: ");
       double roomCharges = scanner.nextDouble();
       
       scanner.nextLine(); // consume newline
       System.out.print("26674 Enter Diagnosis: ");
       String diagnosis = scanner.nextLine();
       
       System.out.print("26674 Enter Treatment Given: ");
       String treatmentGiven = scanner.nextLine();
       
       System.out.print("26674 Enter Treatment Cost: ");
       double treatmentCost = scanner.nextDouble();
       
       System.out.print("26674 Enter Document Cost: ");
       double documentCost = scanner.nextDouble();
       
       System.out.print("26674 Enter Doctor Fee: ");
       double doctorFee = scanner.nextDouble();
       
       System.out.print("26674 Enter Medicine Cost: ");
       double medicineCost = scanner.nextDouble();
       
       // Create HospitalRecord object
       HospitalRecord record = new HospitalRecord(
           1, "2024-01-01", "2024-01-15", hospitalName, address, phoneNumber, email,
           departmentName, departmentCode, doctorName, specialization, doctorEmail,
           doctorPhone, nurseName, shift, experience, patientName, age, gender,
           contactNumber, admissionDate, roomNumber, roomCharges, diagnosis,
           treatmentGiven, treatmentCost, documentCost, doctorFee, medicineCost
       );
       
       // Display all details and bill
       record.displayAllDetails();
       
   } catch (HospitalDataException e) {
       System.out.println("26674 Error: " + e.getMessage());
   } catch (Exception e) {
       System.out.println("26674 Unexpected error: " + e.getMessage());
   } finally {
       scanner.close();
   }
}
}
