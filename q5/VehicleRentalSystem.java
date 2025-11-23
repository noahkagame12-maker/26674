package Kagame_Noah_26674.q5;

//Main Class
import java.util.Scanner;

public class VehicleRentalSystem {
public static void main(String[] args) {
   Scanner scanner = new Scanner(System.in);
   
   try {
       System.out.println("26674 === VEHICLE RENTAL SYSTEM ===");
       
       // Input data
       System.out.print("26674 Enter Company Name: ");
       String companyName = scanner.nextLine();
       
       System.out.print("26674 Enter Company Address: ");
       String address = scanner.nextLine();
       
       System.out.print("26674 Enter Company Phone (10 digits): ");
       String phoneNumber = scanner.nextLine();
       
       System.out.print("26674 Enter Branch Name: ");
       String branchName = scanner.nextLine();
       
       System.out.print("26674 Enter Location Code: ");
       String locationCode = scanner.nextLine();
       
       System.out.print("26674 Enter Vehicle Type: ");
       String vehicleType = scanner.nextLine();
       
       System.out.print("26674 Enter Registration Number: ");
       String registrationNumber = scanner.nextLine();
       
       System.out.print("26674 Enter Daily Rate: $");
       double dailyRate = scanner.nextDouble();
       scanner.nextLine();
       
       System.out.print("26674 Enter Customer Name: ");
       String customerName = scanner.nextLine();
       
       System.out.print("26674 Enter License Number: ");
       String licenseNumber = scanner.nextLine();
       
       System.out.print("26674 Enter Contact Number: ");
       String contactNumber = scanner.nextLine();
       
       System.out.print("26674 Enter Rental Date (YYYY-MM-DD): ");
       String rentalDate = scanner.nextLine();
       
       System.out.print("26674 Enter Return Date (YYYY-MM-DD): ");
       String returnDate = scanner.nextLine();
       
       System.out.print("26674 Enter Rental Days: ");
       int rentalDays = scanner.nextInt();
       scanner.nextLine();
       
       System.out.print("26674 Enter Penalty Charge: $");
       double penaltyCharge = scanner.nextDouble();
       scanner.nextLine();
       
       System.out.print("26674 Enter Payment Mode: ");
       String paymentMode = scanner.nextLine();
       
       System.out.print("26674 Enter Transaction ID: ");
       String transactionId = scanner.nextLine();
       
       // Create RentalRecord object
       RentalRecord rental = new RentalRecord(
           1, "2024-01-01", "2024-01-15", companyName, address, phoneNumber,
           branchName, locationCode, vehicleType, registrationNumber, dailyRate,
           customerName, licenseNumber, contactNumber, rentalDate, returnDate,
           rentalDays, penaltyCharge, paymentMode, transactionId
       );
       
       // Display rental details
       rental.displayRentalDetails();
       
   } catch (RentalDataException e) {
       System.out.println("26674 Error: " + e.getMessage());
   } catch (Exception e) {
       System.out.println("26674 Unexpected error: " + e.getMessage());
   } finally {
       scanner.close();
   }
}
}
