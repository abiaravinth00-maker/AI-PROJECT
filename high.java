import java.util.Scanner;

class BankAccount {
    int accNo;
    String name;
    double balance;

    // create account
    void createAccount(int a, String n, double b) {
        accNo = a;
        name = n;
        balance = b;
    }

    // deposit money
    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: " + amount);
    }

    
    void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance");
        }
    }

    
    void showBalance() {
        System.out.println("Account No: " + accNo);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
    }
}

class high{
    public static void main(String[] args) {

        Scanner st = new Scanner(System.in);
        BankAccount acc = new BankAccount();

        acc.createAccount(1001, "Aravinth", 5000);

        int choice;
        do {
            System.out.println("\n1.Deposit");
            System.out.println("2.Withdraw");
            System.out.println("3.Check Balance");
            System.out.println("4.Exit");
            System.out.print("Enter choice: ");

            choice = st.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount: ");
                    acc.deposit(st.nextDouble());
                    break;

                case 2:
                    System.out.print("Enter amount: ");
                    
                    break;

                case 3:
                    acc.showBalance();
                    break;

                case 4:
                    System.out.println("Thank you for using Bank App");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 4);
    }
}

    

