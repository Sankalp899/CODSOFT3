package Codsoft1;

public class Bankaccount {
     private double balance;
     
     Bankaccount(double initialBalance){
    	 balance = initialBalance;
     }
     
     public double getBalance() {
    	 return balance;
     }
     
     public void deposit(double amount) {
    	 balance += amount;
     }
     
     public boolean withdraw(double amount) {
    	 if(amount<=balance) {
    		 balance -= amount;
    		 return true;
    	 }else {
    		 return false;
    	 }
     }
} 
