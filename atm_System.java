import java.util.Scanner;

// 1. Account Class: Handles individual user data and financial operations
class ATM {
    private final String pin = "1234"; // Default PIN for verification
    private double balance = 5000.0;   // Default Starting Balance
    private boolean isUserAuthenticated = false;

    // Method to verify PIN
    public boolean verifyPIN(String enteredPin) {
        if (this.pin.equals(enteredPin)) {
            this.isUserAuthenticated = true;
            return true;
        }
        return false;
    }

    // Check Balance
    public double checkBalance() {
        return this.balance;
    }

    // Deposit Money
    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.println("Successfully Deposited: Rs. " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    // Withdraw Money
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
        } else if (amount > this.balance) {
            System.out.println("Insufficient balance! Your current balance is: Rs. " + this.balance);
        } else {
            this.balance -= amount;
            System.out.println("Successfully Withdrawn: Rs. " + amount);
        }
    }

    // Check Session State
    public boolean isAuthenticated() {
        return this.isUserAuthenticated;
    }

    // Logout / End Session
    public void logout() {
        this.isUserAuthenticated = false;
        System.out.println("Session ended. Thank you for using our ATM!");
    }
}

// 2. Main Interface Class to run the Simulation
public class atm_System {
    public static void main(String[] args) {
        // Resource optimization: Using try-with-resources to automatically close Scanner
        try (Scanner scanner = new Scanner(System.in)) {
            ATM myAtm = new ATM();
            
            System.out.println("=== WELCOME TO THE ATM SIMULATION SYSTEM ===");
            
            // Security Feature: PIN Verification (Max 3 attempts for a realistic feel)
            int attempts = 3;
            while (attempts > 0) {
                System.out.print("Enter your 4-digit PIN: ");
                String inputPin = scanner.nextLine();
                
                if (myAtm.verifyPIN(inputPin)) {
                    System.out.println("\nAuthentication Successful!\n");
                    break;
                } else {
                    attempts--;
                    System.out.println("Incorrect PIN. Attempts remaining: " + attempts);
                }
            }
            
            // Session Main State Loop
            if (myAtm.isAuthenticated()) {
                boolean running = true;
                while (running) {
                    System.out.println("---------------------------------");
                    System.out.println("1. Check Balance");
                    System.out.println("2. Deposit Money");
                    System.out.println("3. Withdraw Money");
                    System.out.println("4. Exit / End Session");
                    System.out.print("Choose an option (1-4): ");
                    
                    String choice = scanner.nextLine();
                    System.out.println("---------------------------------");
                    
                    switch (choice) {
                        case "1":
                            System.out.println("Current Balance: Rs. " + myAtm.checkBalance());
                            break;
                            
                        case "2":
                            System.out.print("Enter amount to deposit: ");
                            try {
                                double depAmount = Double.parseDouble(scanner.nextLine());
                                myAtm.deposit(depAmount);
                            } catch (NumberFormatException e) {
                                System.out.println("Error: Please enter a valid numerical amount.");
                            }
                            break;
                            
                        case "3":
                            System.out.print("Enter amount to withdraw: ");
                            try {
                                double withAmount = Double.parseDouble(scanner.nextLine());
                                myAtm.withdraw(withAmount);
                            } catch (NumberFormatException e) {
                                System.out.println("Error: Please enter a valid numerical amount.");
                            }
                            break;
                            
                        case "4":
                            myAtm.logout();
                            running = false;
                            break;
                            
                        default:
                            System.out.println("Invalid choice! Please select between 1 and 4.");
                    }
                    System.out.println(); // Space for cleaner UI output
                }
            } else {
                System.out.println("Access Denied. Card Blocked or Session Terminated due to multiple wrong inputs.");
            }
        }
    }
}