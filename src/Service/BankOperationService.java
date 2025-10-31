package Service;

import Entity.Customer;
import Interface.BankOperationInterface;

import java.util.ArrayList;
import java.util.Scanner;

public class BankOperationService implements BankOperationInterface {

    ArrayList<Customer> customers;
    Scanner input = new Scanner(System.in);
    SendEmail sendEmail = new SendEmail();
    SendByMobileNumber sendByMobileNumber = new SendByMobileNumber();

    public BankOperationService(ArrayList<Customer> customers) {
        this.customers = customers;
    }

    @Override
    public void deposit() {
        System.out.println("Enter Customer ID");
        long id = input.nextLong();

        boolean found = false;

        for (Customer customer : customers) {
            if (customer.getId() == id) {
                found = true;
                System.out.println("Enter Amount");
                double amount = input.nextDouble();
                if (amount <= 0) {
                    System.out.println("Invalid Amount");
                    System.out.println("Please enter a positive number");
                } else {
                    customer.setBalance(customer.getBalance() + amount);
                    break;
                }
            }
        }
        if (found == false) {
            System.out.println("Invalid Customer ID");
        }
    }

    @Override
    public void withdraw() {
        System.out.println("Enter Customer ID");
        long id = input.nextLong();

        boolean found = false;
        for (Customer customer : customers) {
            if (customer.getId() == id) {
                found = true;
                System.out.println("Enter withdraw Amount");
                double amount = input.nextDouble();
                if (amount <= 0) {
                    System.out.println("Invalid Amount");
                    System.out.println("Please enter a positive number");
                    break;
                } else if (amount <= customer.getBalance()) {
                    customer.setBalance(customer.getBalance() - amount);
                    break;
                }
            }
        }
        if (found == false) {
            System.out.println("Invalid Customer ID");
        }
    }

    @Override
    public void transfer() {
        System.out.println("Choose which customer will pay. Enter the Customer ID.");
        long sendID = input.nextLong();
        System.out.println("Enter the ID of the customer receiving the payment.");
        long receiveID = input.nextLong();

        Customer sender = null;
        Customer receiver = null;


        for (Customer customer : customers) {
            if (customer.getId() == sendID) {
                sender = customer;
            } else if (customer.getId() == receiveID) {
                receiver = customer;
            }
        }

        System.out.println("Enter transfer Amount : ");
        double amount = input.nextDouble();

        if (sender == null || receiver == null) {
            System.out.println("Invalid Input");
            return;
        }


        if (amount <= 0) {
            System.out.println("Invalid Amount");
            System.out.println("Please enter a positive number");
            return;
        }

        if (amount > sender.getBalance()) {
            System.out.println("Get pul duzelt");
        }

        sender.setBalance(sender.getBalance() - amount);
        System.out.println("Sender-e SMS nece gonderilsin : ");
        System.out.println("1: Email");
        System.out.println("2: Mobile Number");

        switch (input.nextInt()) {
            case 1:
                sendEmail.sendNotification();
                break;
            case 2:
                sendByMobileNumber.sendNotification();
        }

        receiver.setBalance(receiver.getBalance() + amount);

        System.out.println("Receiver-e SMS nece gonderilsin : ");
        System.out.println("1: Email");
        System.out.println("2: Mobile Number");

        switch (input.nextInt()) {
            case 1:
                sendEmail.sendNotification();
                break;
            case 2:
                sendByMobileNumber.sendNotification();
        }
    }
}
