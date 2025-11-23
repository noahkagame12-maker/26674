package Kagame_Noah_26674.q6;

//AccountRecord Class (Final)
final class AccountRecord extends Payment {
 public AccountRecord(int id, String createdDate, String updatedDate, String bankName,
                     String branchCode, String address, String accountNumber,
                     String accountType, double balance, String customerName,
                     String email, String phoneNumber, String transactionId,
                     String transactionType, double amount, double depositAmount,
                     String depositDate, double withdrawalAmount, String withdrawalDate,
                     double loanAmount, double interestRate, int duration,
                     double paymentAmount, String paymentDate) throws BankingDataException {
     super(id, createdDate, updatedDate, bankName, branchCode, address, accountNumber,
           accountType, balance, customerName, email, phoneNumber, transactionId,
           transactionType, amount, depositAmount, depositDate, withdrawalAmount,
           withdrawalDate, loanAmount, interestRate, duration, paymentAmount, paymentDate);
 }
 
 public double calculateInterest() {
     return (getLoanAmount() * getInterestRate() * getDuration()) / 100;
 }
 
 public double getTotalLoanAmount() {
     return getLoanAmount() + calculateInterest();
 }
 
 public void displayAccountDetails() {
     System.out.println("26674 \n=== BANKING SYSTEM - ACCOUNT DETAILS ===");
     System.out.println("26674 Bank: " + getBankName() + " (" + getBranchCode() + ")");
     System.out.println("26674 Customer: " + getCustomerName());
     System.out.println("26674 Account: " + getAccountNumber() + " (" + getAccountType() + ")");
     System.out.println("26674 Balance: $" + getBalance());
     System.out.println("26674 Email: " + getEmail());
     System.out.println("26674 Phone: " + getPhoneNumber());
     
     System.out.println("26674 \n--- Transaction History ---");
     System.out.println("26674 Transaction ID: " + getTransactionId());
     System.out.println("26674 Transaction Type: " + getTransactionType());
     System.out.println("26674 Amount: $" + getAmount());
     System.out.println("26674 Deposit: $" + getDepositAmount() + " on " + getDepositDate());
     System.out.println("26674 Withdrawal: $" + getWithdrawalAmount() + " on " + getWithdrawalDate());
     
     System.out.println("26674 \n--- Loan Information ---");
     System.out.println("26674 Loan Amount: $" + getLoanAmount());
     System.out.println("26674 Interest Rate: " + getInterestRate() + "%");
     System.out.println("26674 Duration: " + getDuration() + " months");
     System.out.println("26674 Interest: $" + calculateInterest());
     System.out.println("26674 Total Loan Amount: $" + getTotalLoanAmount());
     
     System.out.println("26674 \n--- Payment Information ---");
     System.out.println("26674 Payment Amount: $" + getPaymentAmount());
     System.out.println("26674 Payment Date: " + getPaymentDate());
     System.out.println("26674 =======================================");
 }
}
