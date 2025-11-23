package Kagame_Noah_26674.q7;

//Main Class
import java.util.Scanner;

public class RealEstateManagementSystem {
 public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);
     
     try {
         System.out.println("26674 === REAL ESTATE MANAGEMENT SYSTEM ===");
         
         // Input data
         System.out.print("26674 Enter Agency Name: ");
         String agencyName = scanner.nextLine();
         
         System.out.print("26674 Enter Agency Location: ");
         String location = scanner.nextLine();
         
         System.out.print("26674 Enter Agency Phone (10 digits): ");
         String phoneNumber = scanner.nextLine();
         
         System.out.print("26674 Enter Agent Name: ");
         String agentName = scanner.nextLine();
         
         System.out.print("26674 Enter Agent Email: ");
         String agentEmail = scanner.nextLine();
         
         System.out.print("26674 Enter Agent License Number: ");
         String licenseNumber = scanner.nextLine();
         
         System.out.print("26674 Enter Property Code: ");
         String propertyCode = scanner.nextLine();
         
         System.out.print("26674 Enter Property Type: ");
         String propertyType = scanner.nextLine();
         
         System.out.print("26674 Enter Property Price: $");
         double price = scanner.nextDouble();
         scanner.nextLine();
         
         System.out.print("26674 Enter Seller Name: ");
         String sellerName = scanner.nextLine();
         
         System.out.print("26674 Enter Seller Contact: ");
         String sellerContact = scanner.nextLine();
         
         System.out.print("26674 Enter Buyer Name: ");
         String buyerName = scanner.nextLine();
         
         System.out.print("26674 Enter Buyer Email: ");
         String buyerEmail = scanner.nextLine();
         
         System.out.print("26674 Enter Agreement Date (YYYY-MM-DD): ");
         String agreementDate = scanner.nextLine();
         
         System.out.print("26674 Enter Agreement Terms: ");
         String terms = scanner.nextLine();
         
         System.out.print("26674 Enter Payment Amount: $");
         double paymentAmount = scanner.nextDouble();
         scanner.nextLine();
         
         System.out.print("26674 Enter Payment Date (YYYY-MM-DD): ");
         String paymentDate = scanner.nextLine();
         
         System.out.print("26674 Enter Commission Rate (%): ");
         double commissionRate = scanner.nextDouble();
         
         // Create RealEstateRecord object
         RealEstateRecord property = new RealEstateRecord(
             1, "2024-01-01", "2024-01-15", agencyName, location, phoneNumber,
             agentName, agentEmail, licenseNumber, propertyCode, propertyType, price,
             sellerName, sellerContact, buyerName, buyerEmail, agreementDate, terms,
             paymentAmount, paymentDate, commissionRate
         );
         
         // Display real estate details
         property.displayRealEstateDetails();
         
     } catch (RealEstateDataException e) {
         System.out.println("26674 Error: " + e.getMessage());
     } catch (Exception e) {
         System.out.println("26674 Unexpected error: " + e.getMessage());
     } finally {
         scanner.close();
     }
 }
}
