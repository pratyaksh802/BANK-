import java.util.Scanner;

public class Revision9 {
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        // BANKING Program we take deposite we show balance then withdrawl then exit, we
        // use switch case method , then we create separate method and call them in
        // switch cases
        int choice;
        boolean isRunning = true;
        double balance = 0;
        while (isRunning) {
            System.out.println("****************");
            System.out.println("1. SHOW BALANCE");
            System.out.println("2. DEPOSIT");
            System.out.println("3. WITHDRAWL");
            System.out.println("4. EXIT");
            System.out.println("****************");

            System.out.print("Enter your choice (1-4) : ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> showBalance(balance);
                case 2 -> balance = balance + deposit();
                case 3 ->  balance -= withdrawl();
                case 4 -> isRunning = false;
                default -> System.out.println("INVALID CHOICE");
            }

        }

    }

    static void  showBalance(double balance){
        System.out.printf("Your balance is %.2f \n", balance);
    }

    static double deposit() {
        double deposit;
        System.out.print("Enter the deposit amount :");
        deposit = scanner.nextDouble();
        return deposit; 
         

    }

    static double withdrawl(){
        double withdraw;
        System.out.print("How much money you want to withdraw : ");
        withdraw = scanner.nextDouble();
        return withdraw;
    }
}
