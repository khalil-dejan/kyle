package dejan;

public class bankingClass {
    private int accountNo;
    private String name;
    private double balance;
    private int pin;


    public void setAccountNo(int accountNo) {
        this.accountNo = accountNo;
    }

   
    public int getAccountNo() {
        return accountNo;
    }

   
    public void setPin(int pin) {
        this.pin = pin;
    }


    public int getPin() {
        return pin;
    }


    public void setBalance(double balance) {
        this.balance = balance;
    }


    public double getBalance() {
        return balance;
    }


    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }


    public boolean verifyAccount(int accountNo, int pin) {
        return this.accountNo == accountNo && this.pin == pin;
    }
}

    
