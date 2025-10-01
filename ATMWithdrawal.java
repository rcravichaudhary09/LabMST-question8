import java.util.*;

public class ATMWithdrawal {
  public static void main(String[] args) {
   Scanner sc = new Scanner(System.in);
   double balance = 0;
   double withdrawAmount = 0;

   try {
                                                
   System.out.print("Enter current balance: ");
balance = Double.parseDouble(sc.nextLine());

System.out.print("Enter withdrawal amount: ");
withdrawAmount = Double.parseDouble(sc.nextLine());

                                                                                                            
if (withdrawAmount <= 0) {
System.out.println("Invalid withdrawal amount. Must be positive.");
}
                                                                                                                                                                
else if (withdrawAmount % 100 != 0) {
System.out.println("Withdrawal amount must be in multiples of 100.");
}
                                                                                                                                                                                                                    
else if (withdrawAmount > balance) {
System.out.println("Insufficient balance. Withdrawal failed.");
}
                                                                                                                                                                                                                                                                        
else {
balance -= withdrawAmount;
System.out.println("Withdrawal successful. Remaining balance: ₹" + balance);
}

} catch (NumberFormatException e) {
                                                                                                                                                                                                                                                                                                                                                    
System.out.println("Invalid input. Please enter a numeric value.");
} finally {
sc.close();
}
}
}
