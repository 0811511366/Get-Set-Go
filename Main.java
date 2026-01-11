import java.util.Scanner;

class SavingsAccount{
    private String accountHolder;
    private double balance;

    public SavingsAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public String getaccoountHolder(){
        return accountHolder;
    }
    public double getBalance(){
        return balance;
    }

    public void deposit(double amount){
        if (amount > 0){
            balance += amount;
            System.out.println("Deposited $" + amount + ". New Balance: $" + balance);
        }else{
            System.out.println("Invalid deposit amount. Amount must be greater than 0.");

        }
    }

    public void withdraw(double amount){
        if (amount > 0 && amount<=balance){
            balance -= amount;
            System.out.println("Withdraw $" + amount + ". New Balance: $" + balance);
        }else  if (amount==0){
            System.out.println("Invalid withdrawal amount..");
        }else{
            System.out.println("Insufficient funds for withdrawal");
        }
    }
}

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.err.println("==Welcome to your Saving Account===\n");
        System.out.print("Enter your Account holder name: ");
        String name = sc.nextLine();

        System.out.println("Enter Initial deposit amount:");
        double balance = sc.nextDouble();

        SavingsAccount account=new SavingsAccount(name, balance);

        int choice;
        do{
            System.out.println("\n===Menu:===");
            System.out.println("1.Deposit\n2.withdraw\n3.Check Balance\n4.Exit");
            System.out.print("Enter your choice: ");
            choice=sc.nextInt();

            switch (choice){
                case 1:
                    System.out.print("Enter the deposit amount: ");
                    double depositAmount=sc.nextDouble();
                    account.deposit(depositAmount);
                    break;
                case 2:
                    System.out.print("Enter the withdrawal amount: ");
                    double withdrawalAmount=sc.nextDouble();
                    account.withdraw(withdrawalAmount);
                    break;
                case 3:
                    System.out.println("Account Holder: " + account.getaccoountHolder());
                    System.out.println("Balance: $" + account.getBalance());
                case 4:
                    System.out.println("Thank you for using our services");
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid option.");

        }

    }while (choice !=5);
    sc.close();
} 
}