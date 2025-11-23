package Kagame_Noah_26674.q7;

//RealEstateRecord Class (Final)
final class RealEstateRecord extends Commission {
 public RealEstateRecord(int id, String createdDate, String updatedDate, String agencyName,
                        String location, String phoneNumber, String agentName, String agentEmail,
                        String licenseNumber, String propertyCode, String propertyType,
                        double price, String sellerName, String sellerContact, String buyerName,
                        String buyerEmail, String agreementDate, String terms,
                        double paymentAmount, String paymentDate, double commissionRate) throws RealEstateDataException {
     super(id, createdDate, updatedDate, agencyName, location, phoneNumber, agentName,
           agentEmail, licenseNumber, propertyCode, propertyType, price, sellerName,
           sellerContact, buyerName, buyerEmail, agreementDate, terms, paymentAmount,
           paymentDate, commissionRate);
 }
 
 public double calculateCommission() {
     return (getPrice() * getCommissionRate()) / 100;
 }
 
 public void displayRealEstateDetails() {
     System.out.println("26674 \n=== REAL ESTATE MANAGEMENT SYSTEM - PROPERTY DETAILS ===");
     System.out.println("26674 Agency: " + getAgencyName() + " - " + getLocation());
     System.out.println("26674 Agent: " + getAgentName() + " (License: " + getLicenseNumber() + ")");
     System.out.println("26674 Agent Email: " + getEmail());
     
     System.out.println("26674 \n--- Property Information ---");
     System.out.println("26674 Property Code: " + getPropertyCode());
     System.out.println("26674 Property Type: " + getPropertyType());
     System.out.println("26674 Price: $" + getPrice());
     
     System.out.println("26674 \n--- Parties Information ---");
     System.out.println("26674 Seller: " + getSellerName() + " - " + getContactNumber());
     System.out.println("26674 Buyer: " + getBuyerName() + " - " + getBuyerEmail());
     
     System.out.println("26674 \n--- Agreement Details ---");
     System.out.println("26674 Agreement Date: " + getAgreementDate());
     System.out.println("26674 Terms: " + getTerms());
     
     System.out.println("26674 \n--- Financial Details ---");
     System.out.println("26674 Payment Amount: $" + getPaymentAmount());
     System.out.println("26674 Payment Date: " + getPaymentDate());
     System.out.println("26674 Commission Rate: " + getCommissionRate() + "%");
     System.out.println("26674 Commission Amount: $" + calculateCommission());
     System.out.println("26674 =======================================================");
 }
}
