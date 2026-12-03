package vut;

import java.util.Scanner;

/**
 *
 * @author manye
 */
public class BankAppli {

    public static void main(String[] args) {
        UserInput obj = new UserInput();
        obj.Purpose();
    }

}

class UserInput {

    String fullname, accNumber, pin, option;
    int availAmount, depAmount, purpose;
    Scanner input = new Scanner(System.in);

    public void CreateAccount() {
        System.out.print("Enter your fullname: ");
        fullname = input.next();
        System.out.print("Enter an accont number :");
        accNumber = input.next();
        System.out.print("Set up your personal pin(4 DIGITS) :");
        pin = input.next();
        System.out.print("Do you have some money to Deposit now? ");
        option = input.next();
        if (option.toLowerCase().equals("yes")) {
            transection();
            ViewAccount();
        }else if (option.toLowerCase().equals("no")){
        ViewAccount();
        
        }else {
            
            System.out.println("INVALID INPUT");
        }
        
    }

    public void transection() {
        System.out.print("Enter the amount: R");
        depAmount = input.nextInt();
        availAmount += depAmount;
        System.out.println("Available amount: R" + availAmount);
        System.out.println("................................");

    }

    public void ViewAccount() {
        System.out.println(fullname + "'s ACCOUNT DETAILS");
        System.out.println("Acccount number: " + accNumber);
        System.out.println("BALANCE R" + availAmount);
        System.out.println("THANK YOU "+ fullname);
    }

    public void Purpose() {
        System.out.println("WELCOME TO MADUSH BANKING APP");
        System.out.println("Choose purpose:");
        System.out.println("'''''''''''''''''");
        System.out.println("1-Create account");
        System.out.println("2-View account");
        System.out.println("3-Deposit");
        System.out.print("Enter number: ");
        purpose = input.nextInt();
        if (purpose == 1) {
            CreateAccount();
        } else if (purpose == 2) {
            ViewAccount();
        } else if (purpose == 3) {
            transection();
        } else {
            System.out.println("Invalid Input ");
        }

    }

}
