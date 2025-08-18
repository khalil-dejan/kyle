package dejan;

import java.util.Scanner;

public class Appsecb2 {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("HELLO WELCOME TO THE SYSTEM!");
            System.out.println("What do you feel doing today? ");
            System.out.println("1. Banking");
            System.out.println("2. Doctors Appointment");
            System.out.println("3. Shopping");
            
            bankingClass[] bApp = new bankingClass[10];
            int accountCount = 0;
            
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            
            switch (choice) {
                case 1:
                    int resp;
                    do {
                        System.out.println("\n--- BANKING MENU ---");
                        System.out.println("1. Register Account");
                        System.out.println("2. Login Account");
                        System.out.println("3. View All Accounts");
                        System.out.println("4. Exit Banking");
                        System.out.print("Enter Selection: ");
                        int action = sc.nextInt();
                        
                        switch (action) {
                            case 1: // Register
                                bApp[accountCount] = new bankingClass();
                                System.out.print("Enter Account No.: ");
                                bApp[accountCount].setAccountNo(sc.nextInt());
                                System.out.print("Enter Account Pin: ");
                                bApp[accountCount].setPin(sc.nextInt());
                                bApp[accountCount].setBalance(0); // start with 0 balance
                                accountCount++;
                                System.out.println("Account Registered Successfully!");
                                break;
                                
                            case 2: // Login
                                System.out.print("Enter your Account No: ");
                                int accountNo = sc.nextInt();
                                System.out.print("Enter your Pin: ");
                                int pin = sc.nextInt();
                                
                                bankingClass currentAcc = null;
                                int attempts = 3;
                                
                                while (attempts > 0) {
                                    for (bankingClass acc : bApp) {
                                        if (acc != null && acc.verifyAccount(accountNo, pin)) {
                                            currentAcc = acc;
                                            break;
                                        }
                                    }
                                    if (currentAcc != null) break;
                                    
                                    attempts--;
                                    if (attempts == 0) {
                                        System.out.println("ATTEMPT LIMIT REACHED!");
                                        break;
                                    }
                                    System.out.println("INVALID ACCOUNT! Attempts left: " + attempts);
                                    System.out.print("Enter your Account No: ");
                                    accountNo = sc.nextInt();
                                    System.out.print("Enter your Pin: ");
                                    pin = sc.nextInt();
                                }
                                
                                if (currentAcc != null) {
                                    System.out.println("LOGIN SUCCESS!");
                                    int bankResp;
                                    do {
                                        System.out.println("\n--- ACCOUNT MENU ---");
                                        System.out.println("1. Deposit");
                                        System.out.println("2. View Balance");
                                        System.out.println("3. Logout");
                                        System.out.print("Enter choice: ");
                                        int bankAction = sc.nextInt();
                                        
                                        switch (bankAction) {
                                            case 1:
                                                System.out.print("Enter amount to deposit: ");
                                                double amount = sc.nextDouble();
                                                currentAcc.deposit(amount);
                                                System.out.println("Deposit Successful!");
                                                break;
                                            case 2:
                                                System.out.println("Current Balance: " + currentAcc.getBalance());
                                                break;
                                            case 3:
                                                System.out.println("Logging out...");
                                                break;
                                            default:
                                                System.out.println("Invalid option!");
                                        }
                                        bankResp = (bankAction == 3) ? 0 : 1;
                                    } while (bankResp == 1);
                                }
                                break;
                                
                            case 3: // View All
                                System.out.println("\n--- ALL ACCOUNTS ---");
                                for (bankingClass acc : bApp) {
                                    if (acc != null) {
                                        System.out.println("Account No: " + acc.getAccountNo() + " | Balance: " + acc.getBalance());
                                    }
                                }
                                break;
                                
                            case 4: // Exit Banking
                                System.out.println("Exiting Banking...");
                                resp = 0;
                                continue;
                                
                            default:
                                System.out.println("Invalid Selection!");
                        }
                        
                        System.out.print("Do you want to continue in Banking? (1=Yes, 0=No): ");
                        resp = sc.nextInt();
                    } while (resp == 1);
                    break;
                    
                case 2:
                    System.out.println("Doctors Appointment feature coming soon!");
                    break;
                case 3:
                    System.out.println("Shopping feature coming soon!");
                    break;
                default:
                    System.out.println("Invalid Selection!");
            }
        }
    }
}