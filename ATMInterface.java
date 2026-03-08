import java.util.Scanner;
class BankAccount {
     double balance;

    BankAccount(double balance) {
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Amount deposited: " + amount);
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Amount withdrawn:" + amount);
        } else {
            System.out.println("Insufficient balance!");
         }
    }
    void checkbalance() {
        System.out.println("current balance:" + balance);
     }
    }
    class ATM {
        BankAccount account;
        ATM(BankAccount account) {
            this.account = account;
        }

        void showmenu() {
            Scanner scanner = new Scanner(System.in);

            while(true) {
                System.out.println("\n---ATM Menu---");
                System.out.println("1. check balance");
                System.out.println("2. deposit");
                System.out.println("3. withdraw");
                System.out.println("4. exit");
                System.out.println("choose option:");

                int choice = scanner.nextInt();

                switch(choice) {
                    case 1 -> account.checkbalance();
                    case 2 -> {
                        System.out.println("enter deposit amount");
                        double depositAmount = scanner.nextDouble();
                        account.deposit(depositAmount);
                    }
                    case 3 -> {
                        System.out.println("enter withdraw amount");
                        double withdrawAmount = scanner.nextDouble();
                        account.withdraw(withdrawAmount);
                    }
                    case 4 -> {
                        System.out.println("Thank you for using the ATM.!");
                        scanner.close();
                        return;
                    }
                    default -> System.out.println("invalid option!");
                }
             }
        }
    }

    public class ATMInterface {
        public static void main(String[] args) {
            BankAccount userAccount = new BankAccount(1000);
            ATM atm = new ATM(userAccount);
            atm.showmenu();
        }
    }


    

