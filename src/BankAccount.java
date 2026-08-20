import java.util.*;
 class BankAccount {
     private String accountNumber;
     private double balance;
     private String pincode;
     private String accountHolder;
     private String accountType;
     private List<String> transactionHistory;
     private double dailyWithdrawableLimit;
     private double dailyWithdrawnAmount;
     private static int accountCounter = 1000;
     private int wrongPinAttempts = 0;
     private boolean isAccountLocked = false;

     BankAccount(String accountHolder, String accountType, Double initialBalance, String pin) {

         if (accountHolder == null || accountHolder.isEmpty()) {
             throw new IllegalArgumentException("AccountHolder can't be empty");
         }
         if (accountType == null || accountType.isEmpty()) {
             throw new IllegalArgumentException("AccountType can't be empty");
         }
         if (initialBalance < 0) {
             throw new IllegalArgumentException("Initial Balance can't be negative");
         }
         if (pin == null || pin.isEmpty()) {
             throw new IllegalArgumentException("Pin cant be empty");
         }
         if(pin.length()<4||pin.length()>6){
             throw  new IllegalArgumentException("Pin must be 4-6 characters");
         }
         for(char c:pin.toCharArray()){
             if(!Character.isDigit(c)){
                 throw new IllegalArgumentException("Pin should must contain only Digits");
             }
         }

         this.accountNumber = "ACC" + (++accountCounter);
         this.balance = initialBalance;
         this.pincode = pin;
         this.transactionHistory = new ArrayList<>();
         this.accountHolder = accountHolder;
         this.accountType = accountType;


         this.dailyWithdrawableLimit = accountType.equals("SAVINGS") ? 500000 : 100000;
         this.dailyWithdrawnAmount = 0;
         this.transactionHistory.add("Account created with balance: " + initialBalance);

     }


 public void setAccountHoler(String accountHolder) {
         for (char c : accountHolder.toCharArray()) {
             if (!Character.isLetter(c) && c != ' ') {
                 System.out.println("Account Holder contains only Letters and space");
                 return;
             }
         }
         if (accountHolder.length() < 3) {
             System.out.println("Account Holder length should minimum of 3");
             return;
         }
         this.accountHolder = accountHolder;
     }

 public void setAccountType(String accountType) {
         if (accountType == null || accountType.isEmpty()) {
             System.out.println("Account Type cant be empty");
             return;
         }

         if (!accountType.equals("SAVINGS") && !accountType.equals("CHECKING")) {
             System.out.println("Account should be SAVINGS OR CHECKING");
             return;
         }
         this.accountType = accountType;
     }

 public void setBalance(double balance) {
         if (balance <= 0) {
             System.out.println("Balance cannot be negative");
             return;
         }
         if (balance > 100000000) {
             System.out.println("Balance cannot be greater than million");
             return;
         }
         this.balance = balance;

     }

 public void setPincode(String pincode) {
         if (pincode == null || pincode.length() < 4 || pincode.length() > 6) {
             System.out.println("Pincode not valid");
             return;
         }
         for (char c : pincode.toCharArray()) {
             if (!Character.isDigit(c)) {
                 System.out.println("Pincode not valid");
                 return;
             }

         }
         this.pincode = pincode;
     }

 public void deposit(double amount) {
         if (amount <= 0) {
             System.out.println("Deposit amount must be greater than 0");
             return;
         }
         if (balance + amount > 100000000) {
             System.out.println("Deposit exceeds the maximum limit");
             return;
         }

         if (amount > 100000000) {
             System.out.println("Transaction limit exceeds");
             return;
         }
         this.balance += amount;
         this.transactionHistory.add("Deposit: " + amount + ", Balance: " + balance);
         System.out.println("Deposit is sucessfull. New balance: " + balance);
     }

 public void withdraw(double amount, String pin) {
         if (isAccountLocked) {
             System.out.println("Account is locked");
             return;
         }
         if (pin.equals(this.pincode)) {
             wrongPinAttempts = 0;
             System.out.println("PIN is correct");
         } else {
             wrongPinAttempts++;
             if (wrongPinAttempts >= 3) {
                 System.out.println("Account locked after 3 wrong attempts");
                 isAccountLocked = true;
                 return;
             }
             System.out.println("Incorret pin");
             return;
         }
         if (amount <= 0) {
             System.out.println("Please enter a valid Amount");
             return;
         }
         if (amount > 100000000) {
             System.out.println("Amount should not be gerater than 100000000 ");
             return;
         }
         if (amount > balance) {
             System.out.println("Insufficent Balance");
             return;
         }
         if ((dailyWithdrawnAmount + amount) > dailyWithdrawableLimit) {
             System.out.println("Daily Limit exceeds");
             return;
         }
         balance -= amount;
         dailyWithdrawnAmount += amount;
         transactionHistory.add("Withdrawl -" + amount + ", Balance -" + balance);
         System.out.println("Withdrawl Sucessfull. New balance: " + balance);
     }

 public double getBalance(String pin) {
         if (!pin.equals(this.pincode)) {
             System.out.println("Wrong PIN");

             return -1;
         }
         System.out.println("Balance: " + balance);
         return balance;
     }

 public void changePin(String oldPin, String newPin) {

         if (!oldPin.equals(this.pincode)) {
             System.out.println("Incorrect Oldpin");
             return;
         }
         if (newPin.length() > 6 || newPin.length() < 4) {
             System.out.println("Pin should be minimum of 4 digit maximum of 6 digit ");
             return;
         }
         for (char c : newPin.toCharArray()) {
             if (!Character.isDigit(c)) {
                 System.out.println("Pin should contains only digits");
                 return;
             }
         }
         if (newPin.equals(oldPin)) {
             System.out.println("New pin cant be same as your old Pin");
             return;
         }
         this.pincode = newPin;
         System.out.println("Pincode set Successfully");
     }

 public List<String>getTransactionHistory(String pin) {
         if (!pin.equals(this.pincode)) {
             System.out.println("Incorrect Pincode");
             return null;
         }
         System.out.println("Transaction History :"+transactionHistory);
         return transactionHistory;
     }

public String toString(){
    return "BankAccount{ accountNumber= "+ accountNumber+", accountHolder= "+accountHolder +", accountType= "+accountType+", balance= "+ balance+", pincode= **"+pincode.substring(pincode.length()-2)+"}";

}

 }
class Main{
     public static void main(String[] args) {
         BankAccount b1=new BankAccount("Divakar","Surnder",7000.00,"44445");
         b1.getBalance("44445");
     }
}








//  - isDailyLimitExceeded() — check if daily withdrawal limit reached
//  - resetDailyLimit() — reset at end of day (conceptual)
//  - transfer(BankAccount toAccount, double amount, String pin) — cross-account transfer
//
//toString(): masked sensitive data