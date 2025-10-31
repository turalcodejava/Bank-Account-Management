package Service;

import java.util.Scanner;

public class MainProcessService {

    static {
        System.out.println("Welcome Account Management System");
    }


    public static void mainProcess() {
        boolean next = true;
        Scanner input = new Scanner(System.in);
        CustomerService customerService = new CustomerService();
        BankOperationService bankOperation = new BankOperationService(CustomerService.customers);
        while (next) {
            System.out.println("Select the process you want?");
            System.out.println("1. Create Customer");
            System.out.println("2. Delete Customers");
            System.out.println("3. Show Customers");
            System.out.println("4. Update Customer");
            System.out.println("5. Search Customer");
            System.out.println("6. Bank Operations");
            System.out.println("7. Exit");
            switch (input.nextInt()) {
                case 1:
                    customerService.addCustomer();
                    break;
                case 2:
                    customerService.deleteCustomer();
                    break;
                case 3:
                    customerService.showCustomers();
                    break;
                case 4:
                    customerService.updateCustomer();
                    break;
                case 5:
                    customerService.searchCustomer();
                    break;
                case 6:
                    boolean nextBankOperation = true;
                    while (nextBankOperation) {
                        System.out.println("Welcome Bank Operation");
                        System.out.println("1. Deposit");
                        System.out.println("2. Withdraw");
                        System.out.println("3. Transfer");
                        System.out.println("4. Exit");
                        switch (input.nextInt()) {
                            case 1:
                                bankOperation.deposit();
                                break;
                            case 2:
                                bankOperation.withdraw();
                                break;
                            case 3:
                                bankOperation.transfer();
                                break;
                            case 4:
                                nextBankOperation = false;
                                break;
                            default:
                                System.out.println("Wrong input");
                                break;
                        }
                        System.out.println("Choose your choice");
                    }
                    break;
                case 7:
                    next = false;
                    break;
                default:
                    System.out.println("Invalid input");
                    System.out.println("Please select a valid option");
            }
        }
        System.out.println("Goodbye!");
    }
}
