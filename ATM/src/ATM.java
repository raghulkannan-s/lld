import com.atm.service.AtmService;
import com.atm.utils.UI;
import java.util.Scanner;


public class ATM {

    public static void main(String[] args) throws Exception {
        while (true) {
            start();
        }
    }



    public static void start(){

        UI ui = new UI();
        Scanner sc = new Scanner(System.in);

        System.out.println("--------------------------");
        System.out.println("Welcome to my ATM !");
        System.out.println("--------------------------");
        System.out.print("Enter Card Number (20) : ");
        String card = sc.next();
        System.out.print("Enter PIN (1234) : ");
        String pin = sc.next();
        System.out.println("--------------------------");

        AtmService atm = new AtmService(card, pin);

        boolean check = atm.verify();
        if( check == false ){
            return;
        }
        
        ui.displayMenu();

        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                atm.checkBalance();
                tryAgain();
                break;

            case 2:
                System.out.print("Deposit Amount : ");
                double depositCash = sc.nextDouble();
                atm.deposit(depositCash);
                atm.checkBalance();
                tryAgain();
                break;

            case 3:
                System.out.println("Withdraw Amount : ");
                double withdrawCash = sc.nextDouble();
                atm.withdraw(withdrawCash);
                atm.checkBalance();
                tryAgain();
                break;

            case 4:
                System.out.println("Thank you for using our ATM service!");
                break;

            default:
                System.out.println("Invalid choice. Please try again.");
                break;
        }

    }

    public static void tryAgain(){
        System.out.println("-------------------------------");
        System.out.println("Do you want to try again? (y/n)");
        System.out.print("Choice : ");
        System.out.println("-------------------------------");
        Scanner sc = new Scanner(System.in);
        char choice = sc.next().charAt(0);
        if(choice == 'y'){
            sc.close();
            start();
        } else {
            System.out.println("Thank you for using our ATM service!");
            System.exit(0);
        }
        sc.close();
    }

    }
