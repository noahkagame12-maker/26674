package Kagame_Noah_26674.q8;

//LibraryRecord Class (Final)
final class LibraryRecord extends Record {
 public LibraryRecord(int id, String createdDate, String updatedDate, String libraryName,
                     String location, String phoneNumber, String sectionName, String sectionCode,
                     String title, String author, String ISBN, String memberName, int memberId,
                     String contactNumber, String borrowDate, String returnDate,
                     double fineAmount, int daysLate, String paymentDate, String paymentMode) throws LibraryDataException {
     super(id, createdDate, updatedDate, libraryName, location, phoneNumber, sectionName, sectionCode,
           title, author, ISBN, memberName, memberId, contactNumber, borrowDate, returnDate,
           fineAmount, daysLate, paymentDate, paymentMode);
 }
 
 public double calculateFine() {
     return getFineAmount() * getDaysLate();
 }
 
 public void displayLibraryDetails() {
     System.out.println("26674 \n=== LIBRARY MANAGEMENT SYSTEM - BORROWING DETAILS ===");
     System.out.println("26674 Library: " + getLibraryName() + " - " + getLocation());
     System.out.println("26674 Section: " + getSectionName() + " (" + getSectionCode() + ")");
     
     System.out.println("26674 \n--- Book Information ---");
     System.out.println("26674 Title: " + getTitle());
     System.out.println("26674 Author: " + getAuthor());
     System.out.println("26674 ISBN: " + getISBN());
     
     System.out.println("26674 \n--- Member Information ---");
     System.out.println("26674 Member: " + getMemberName() + " (ID: " + getMemberId() + ")");
     System.out.println("26674 Contact: " + getContactNumber());
     
     System.out.println("26674 \n--- Borrowing Details ---");
     System.out.println("26674 Borrow Date: " + getBorrowDate());
     System.out.println("26674 Return Date: " + getReturnDate());
     System.out.println("26674 Days Late: " + getDaysLate());
     
     System.out.println("26674 \n--- Fine Details ---");
     System.out.println("26674 Fine per Day: $" + getFineAmount());
     System.out.println("26674 Total Fine: $" + calculateFine());
     
     System.out.println("26674 \n--- Payment Information ---");
     System.out.println("26674 Payment Date: " + getPaymentDate());
     System.out.println("26674 Payment Mode: " + getPaymentMode());
     System.out.println("26674 ====================================================");
 }
}
