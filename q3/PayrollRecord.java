package Kagame_Noah_26674.q3;

import com.company.payroll.PayrollDataException;
import com.company.payroll.Salary;

//PayrollRecord Class (Final)
final class PayrollRecord extends Salary {
public PayrollRecord(int id, String createdDate, String updatedDate, String companyName,
                   String address, String phoneNumber, String email, String departmentName,
                   String departmentCode, String managerName, String managerEmail,
                   String phone, String employeeName, int employeeId, String designation,
                   String contactNumber, int totalDays, int presentDays, int leaveDays,
                   double housingAllowance, double transportAllowance, double taxDeduction,
                   double loanDeduction, double basicSalary) throws PayrollDataException {
   super(id, createdDate, updatedDate, companyName, address, phoneNumber, email,
         departmentName, departmentCode, managerName, managerEmail, phone,
         employeeName, employeeId, designation, contactNumber, totalDays, presentDays, leaveDays,
         housingAllowance, transportAllowance, taxDeduction, loanDeduction, basicSalary);
}

public double calculateNetSalary() {
   return getBasicSalary() + getTotalAllowances() - getTotalDeductions();
}

public void displayPayrollDetails() {
   System.out.println("26674 \n=== EMPLOYEE PAYROLL SYSTEM - PAYROLL DETAILS ===");
   System.out.println("26674 Company: " + getCompanyName());
   System.out.println("26674 Department: " + getDepartmentName() + " (" + getDepartmentCode() + ")");
   System.out.println("26674 Manager: " + getManagerName());
   System.out.println("26674 Employee: " + getEmployeeName() + " (ID: " + getEmployeeId() + ")");
   System.out.println("26674 Designation: " + getDesignation());
   System.out.println("26674 Attendance: " + getPresentDays() + "/" + getTotalDays() + " days present");
   
   System.out.println("26674 \n--- Salary Breakdown ---");
   System.out.println("26674 Basic Salary: $" + getBasicSalary());
   System.out.println("26674 Housing Allowance: $" + getHousingAllowance());
   System.out.println("26674 Transport Allowance: $" + getTransportAllowance());
   System.out.println("26674 Total Allowances: $" + getTotalAllowances());
   System.out.println("26674 Tax Deduction: $" + getTaxDeduction());
   System.out.println("26674 Loan Deduction: $" + getLoanDeduction());
   System.out.println("26674 Total Deductions: $" + getTotalDeductions());
   System.out.println("26674 Gross Salary: $" + getGrossSalary());
   System.out.println("26674 Net Salary: $" + calculateNetSalary());
   System.out.println("26674 =================================================");
}
}
