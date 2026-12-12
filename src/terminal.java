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
            System.out.println("6 - Change Password or login or Secret Word");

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
                    if(amountT>=100000){
                        System.out.println("Write Your CVV and Secret word");
                        int cvvCheck = sc.nextInt();
                        sc.nextLine();
                        String SW_check =sc.nextLine();
                        if(cvvCheck== acc.CVV && acc.secret_word.equals(SW_check)){
                            if(acc.balance<amountT && amountT>0){
                                System.err.println("You dont have this much");
                                break;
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
                                    break;
                                }
                                else{

                                    System.err.println("Wrong password");
                                    break;

                                }
                            }
                        }
                        else{
                            System.err.println("Wrong CVV or SecretWord");
                            break;
                        }
                    }
                    else {
                        if (acc.balance < amountT && amountT > 0) {
                            System.err.println("You dont have this much");
                            break;
                        } else if (acc.balance >= amountT && amountT > 0) {
                            System.out.println("Transfer to whom?");
                            sc.nextLine();

                            String transName = sc.nextLine();
                            System.out.println("Write your password:");
                            String passCheck = sc.nextLine();
                            if (passCheck.equals(acc.password)) {
                                System.out.println("You transfered " + amountT + " som to " + transName);
                                acc.balance -= amountT;
                                System.out.println("Your current balance: " + acc.balance);
                                break;
                            } else {

                                System.err.println("Wrong password");
                                break;

                            }
                        }
                    }
                case 6:
                    sc.nextLine();

                    System.out.println("1 - change password");
                    System.out.println("2 - change login");
                    System.out.println("3 - change secret word");
                    int choice1 = sc.nextInt();
                    switch (choice1){
                        case 1:
                            System.out.print("New password:");
                            sc.nextLine();
                            acc.password = sc.nextLine();
                            System.out.println("Password succesfully changed ");
                            break;
                        case 2:

                            System.out.println("New login:");
                            sc.nextLine();
                            acc.login = sc.nextLine();
                            System.out.println("Login succesfully changed");
                            break;

                        case 3:
                            System.out.println("New Secret Word");
                            sc.nextLine();
                            acc.secret_word = sc.nextLine();
                            System.out.println("Secret Word succesfully changed");
                            break;
                        default:
                            System.out.println();
                    }
                    break;


                default:
                    System.out.println();

            }
        }
    }
}
