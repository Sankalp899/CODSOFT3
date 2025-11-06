package Codsoft1;

import java.util.Scanner;

public class ATM  {
    
     private Bankaccount account;
     
     private Scanner sc = new Scanner(System.in);
     
     ATM(Bankaccount account){
    	 this.account = account;
     }
     
     public void start() {
    	 while(true) {
    		 System.out.println("\n ATM Options");
    		 System.out.println("1. Withdraw");
    		 System.out.println("2. Deposit");
    		 System.out.println("3. Check balance");
    		 System.out.println("4. Exit ");
    		 
    		 System.out.println("Choose option");
    		 
    		 int choice = sc.nextInt();
    		 
    		 switch(choice) {
    		 case 1: System.out.println("Enter the amount to withdraw:");
    		         double w = sc.nextDouble();
    		         if(account.withdraw(w)) {
    		        	 System.out.println("Withdraw successful!!1");
    		         }else {
    		        	 System.out.println("Insufficent balance");
    		         }
    		         break;
    		         
    		 case 2: System.out.println("Enter the amount to deposit:");
    		 		 double d = sc.nextDouble();
    		 		 if(d>0) {
    		 			 account.deposit(d);
    		 			 System.out.println("Deposit successful");
    		 		 }else {
    		 			 System.out.println("Invalid ammount");
    		 		 }
    		 		 break;
    		 		 
    		 case 3: System.out.println("Current balance"+account.getBalance());
    		 		 break;
    		 		 
    		 case 4: System.out.println("Thank you for using ATM");
    		         return;
    		         
    		 default: System.out.println("Invalid choice");        
    		 }
    	 }
     }
     
     public static void main(String args[]) {
    	 Bankaccount user = new Bankaccount(10000);
    	 ATM atm = new ATM(user);
    	 atm.start();
     }
}
