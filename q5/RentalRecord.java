package Kagame_Noah_26674.q5;

import com.vehicle.rental.Invoice;
import com.vehicle.rental.RentalDataException;

//RentalRecord Class (Final)
final class RentalRecord extends Invoice {
public RentalRecord(int id, String createdDate, String updatedDate, String companyName,
                  String address, String phoneNumber, String branchName, String locationCode,
                  String vehicleType, String registrationNumber, double dailyRate,
                  String customerName, String licenseNumber, String contactNumber,
                  String rentalDate, String returnDate, int rentalDays,
                  double penaltyCharge, String paymentMode, String transactionId) throws RentalDataException {
   super(id, createdDate, updatedDate, companyName, address, phoneNumber, branchName,
         locationCode, vehicleType, registrationNumber, dailyRate, customerName,
         licenseNumber, contactNumber, rentalDate, returnDate, rentalDays,
         penaltyCharge, paymentMode, transactionId);
}

public double calculateTotalCharge() {
   return getRentalCharge() + getPenaltyCharge();
}

public void displayRentalDetails() {
   System.out.println("26674 \n=== VEHICLE RENTAL SYSTEM - RENTAL DETAILS ===");
   System.out.println("26674 Company: " + getCompanyName());
   System.out.println("26674 Branch: " + getBranchName() + " (" + getLocationCode() + ")");
   System.out.println("26674 Vehicle: " + getVehicleType() + " (" + getRegistrationNumber() + ")");
   System.out.println("26674 Daily Rate: $" + getDailyRate());
   System.out.println("26674 Customer: " + getCustomerName());
   System.out.println("26674 License: " + getLicenseNumber());
   System.out.println("26674 Contact: " + getContactNumber());
   System.out.println("26674 Rental Period: " + getRentalDate() + " to " + getReturnDate());
   System.out.println("26674 Rental Days: " + getRentalDays());
   
   System.out.println("26674 \n--- Charges Breakdown ---");
   System.out.println("26674 Rental Charge: $" + getRentalCharge());
   System.out.println("26674 Penalty Charge: $" + getPenaltyCharge());
   System.out.println("26674 Total Charge: $" + calculateTotalCharge());
   
   System.out.println("26674 \n--- Payment Information ---");
   System.out.println("26674 Payment Mode: " + getPaymentMode());
   System.out.println("26674 Transaction ID: " + getTransactionId());
   System.out.println("26674 =============================================");
}
}
