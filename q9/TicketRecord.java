package Kagame_Noah_26674.q9;

//TicketRecord Class (Final)
final class TicketRecord extends Invoice {
 public TicketRecord(int id, String createdDate, String updatedDate, String airlineName,
                    String address, String contactEmail, String flightNumber,
                    String destination, String departureTime, String passengerName,
                    String passportNumber, String nationality, String seatNumber,
                    String seatType, String ticketNumber, double price,
                    double baggageWeight, double baggageFee, String paymentDate,
                    String paymentMode) throws AirlineDataException {
     super(id, createdDate, updatedDate, airlineName, address, contactEmail, flightNumber,
           destination, departureTime, passengerName, passportNumber, nationality,
           seatNumber, seatType, ticketNumber, price, baggageWeight, baggageFee,
           paymentDate, paymentMode);
 }
 
 public double generateInvoice() {
     return getPrice() + getBaggageFee();
 }
 
 public void displayTicketDetails() {
     System.out.println("26674 \n=== AIRLINE TICKETING SYSTEM - FLIGHT DETAILS ===");
     System.out.println("26674 Airline: " + getAirlineName());
     System.out.println("26674 Flight: " + getFlightNumber() + " to " + getDestination());
     System.out.println("26674 Departure: " + getDepartureTime());
     
     System.out.println("26674 \n--- Passenger Information ---");
     System.out.println("26674 Passenger: " + getPassengerName());
     System.out.println("26674 Passport: " + getPassportNumber());
     System.out.println("26674 Nationality: " + getNationality());
     System.out.println("26674 Seat: " + getSeatNumber() + " (" + getSeatType() + ")");
     
     System.out.println("26674 \n--- Ticket Information ---");
     System.out.println("26674 Ticket Number: " + getTicketNumber());
     System.out.println("26674 Base Price: $" + getPrice());
     System.out.println("26674 Baggage: " + getBaggageWeight() + "kg");
     System.out.println("26674 Baggage Fee: $" + getBaggageFee());
     
     System.out.println("26674 \n--- Payment Information ---");
     System.out.println("26674 Payment Date: " + getPaymentDate());
     System.out.println("26674 Payment Mode: " + getPaymentMode());
     System.out.println("26674 Total Fare: $" + generateInvoice());
     System.out.println("26674 ===============================================");
 }
}
