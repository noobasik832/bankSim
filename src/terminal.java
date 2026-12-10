import java.util.Scanner;

public class terminal {
    Scanner sc = new Scanner(System.in);
    public boolean login(account ac){

        System.out.println("Welcome to your bank");
        System.out.println("Enter your login and password");
        String entlog = sc.nextLine();
        String entPass = sc.nextLine();
        if (entlog.equals(ac.login) && entPass.equals(ac.password)){
            return true;
        }
        else{
            return false;
        }
    }

    public void menu(account acc){
        int choice = 0;
        while(choice!=5) {
            System.out.println("\n 1 - show current balance");
            System.out.println("2 - withdrawal money");
            System.out.println("3 - deposit money");
            System.out.println("4 - transfer money");
            System.out.println("5 - Quit");

            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Your current balance: " + acc.balance);
                    break;
                case 2:
                    System.out.println("How many you want to take?");
                    double amount = sc.nextDouble();
                    if (acc.balance < amount) {
                        System.err.println("Your balance is only " + acc.balance);

                    } else {
                        acc.balance -= amount;
                    }
                    break;
                case 3:
                    System.out.println("How many you want to deposit?");
                    double amountD = sc.nextDouble();
                    if (amountD <= 0) {
                        System.err.println("Invalid");
                    } else {
                        acc.balance += amountD;
                    }
                    break;
                case 4:
                    System.out.println("How much do you wanna transfer?");
                    double amountT = sc.nextDouble();
                    if(acc.balance<amountT && amountT>0){
                        System.err.println("You dont have this much");
                    }
                    else if (acc.balance>=amountT && amountT>0) {
                        System.out.println("Transfer to whom?");

                        String transName = sc.nextLine();
                        System.out.println("Write your password:");
                        String passCheck = sc.nextLine();
                        if (passCheck.equals(acc.password)){
                            System.out.println("You transfered "+amountT+" som to "+transName);
                            acc.balance-=amountT;
                            System.out.println("Your current balance: " + acc.balance);
                        }
                        else{

                            System.err.println("Wrong password");

                        }
                    }
                default:
                    System.out.println();

            }
        }
    }
}
