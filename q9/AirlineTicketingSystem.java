package Kagame_Noah_26674.q9;

//Main Class
import java.util.Scanner;

public class AirlineTicketingSystem {
 public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);
     
     try {
         System.out.println("26674 === AIRLINE TICKETING SYSTEM ===");
         
         // Input data
         System.out.print("26674 Enter Airline Name: ");
         String airlineName = scanner.nextLine();
         
         System.out.print("26674 Enter Airline Address: ");
         String address = scanner.nextLine();
         
         System.out.print("26674 Enter Contact Email: ");
         String contactEmail = scanner.nextLine();
         
         System.out.print("26674 Enter Flight Number: ");
         String flightNumber = scanner.nextLine();
         
         System.out.print("26674 Enter Destination: ");
         String destination = scanner.nextLine();
         
         System.out.print("26674 Enter Departure Time: ");
         String departureTime = scanner.nextLine();
         
         System.out.print("26674 Enter Passenger Name: ");
         String passengerName = scanner.nextLine();
         
         System.out.print("26674 Enter Passport Number: ");
         String passportNumber = scanner.nextLine();
         
         System.out.print("26674 Enter Nationality: ");
         String nationality = scanner.nextLine();
         
         System.out.print("26674 Enter Seat Number: ");
         String seatNumber = scanner.nextLine();
         
         System.out.print("26674 Enter Seat Type (Economy/Business): ");
         String seatType = scanner.nextLine();
         
         System.out.print("26674 Enter Ticket Number: ");
         String ticketNumber = scanner.nextLine();
         
         System.out.print("26674 Enter Ticket Price: $");
         double price = scanner.nextDouble();
         scanner.nextLine();
         
         System.out.print("26674 Enter Baggage Weight (kg): ");
         double baggageWeight = scanner.nextDouble();
         
         System.out.print("26674 Enter Baggage Fee: $");
         double baggageFee = scanner.nextDouble();
         scanner.nextLine();
         
         System.out.print("26674 Enter Payment Date (YYYY-MM-DD): ");
         String paymentDate = scanner.nextLine();
         
         System.out.print("26674 Enter Payment Mode: ");
         String paymentMode = scanner.nextLine();
         
         // Create TicketRecord object
         TicketRecord ticket = new TicketRecord(
             1, "2024-01-01", "2024-01-15", airlineName, address, contactEmail,
             flightNumber, destination, departureTime, passengerName, passportNumber,
             nationality, seatNumber, seatType, ticketNumber, price, baggageWeight,
             baggageFee, paymentDate, paymentMode
         );
         
         // Display ticket details
         ticket.displayTicketDetails();
         
     } catch (AirlineDataException e) {
         System.out.println("26674 Error: " + e.getMessage());
     } catch (Exception e) {
         System.out.println("26674 Unexpected error: " + e.getMessage());
     } finally {
         scanner.close();
     }
 }
}
