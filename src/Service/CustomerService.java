package Service;

import Entity.Customer;
import Interface.CustomerInterface;

import java.util.ArrayList;
import java.util.Scanner;

public class CustomerService implements CustomerInterface {

    public static ArrayList<Customer> customers = new ArrayList<>();

    private final Scanner sc = new Scanner(System.in);

    @Override
    public void addCustomer() {
        Customer customer = new Customer();
        System.out.println("Customer start is added to the customers list");
        System.out.println("Customer new name");
        customer.setName(sc.next());
        System.out.println("Customer new last name");
        customer.setLastName(sc.next());
        System.out.println("Customer new email");
        System.out.println("Example : turalhuseynli@gmail.com");
        customer.setEmail(sc.next());
        System.out.println("Customer new phone number");
        System.out.println("Example : +994518468551");
        customer.setPhoneNumber(sc.next());
        System.out.println("Customer new card number");
        System.out.println("Example : Kartin kodu 16 reqemli olmalidir (4098584493843146)");
        customer.setCardNumber(sc.next());
        customers.add(customer);
        System.out.println("Customer added to the customers list");
        System.out.println(customers);
    }

    @Override
    public void deleteCustomer() {
        System.out.println("Enter Customer ID");
        long id = sc.nextLong();
        for (Customer customer : customers) {
            if (customer.getId() == id) {
                customers.remove(customer);
                System.out.println("Customer is removed from the customers list");
                break;
            } else {
                System.out.println("Customer ID does not exist");
            }
        }
    }

    @Override
    public void showCustomers() {
        if (customers.isEmpty()) {
            System.out.println("Customer list is empty");
        } else {
            for (Customer customer : customers) {
                System.out.println(customer);
            }
        }
    }

    @Override
    public void updateCustomer() {
        System.out.println("Enter Customer ID");
        long id = sc.nextLong();

        for (Customer customer : customers) {
            if (customer.getId() == id) {
                System.out.println("Customer new name");
                customer.setName(sc.next());
                System.out.println("Customer new last name");
                customer.setLastName(sc.next());
                System.out.println("Customer new email");
                customer.setEmail(sc.next());
                System.out.println("Customer new phone number");
                customer.setPhoneNumber(sc.next());
                System.out.println("Customer new card number");
                customer.setCardNumber(sc.next());
                System.out.println("Customer updated successfully");
                break;
            } else {
                System.out.println("Customer not found");
            }
        }
    }

    @Override
    public void searchCustomer() {
        for (Customer customer : customers) {
            System.out.println("Listde axtarmaq istediyiniz bolmeni qeyd edin :");
            System.out.println("1. Ada gore : ");
            System.out.println("2. Soyada gore : ");
            System.out.println("3. Emaile gore : ");
            switch (sc.next()) {
                case "1":
                    if (customer.getName().contains(sc.next())) {
                        System.out.println(customer);
                    }
                    break;
                case "2":
                    if (customer.getLastName().contains(sc.next())) {
                        System.out.println(customer);
                    }
                    break;
                case "3":
                    if (customer.getEmail().contains(sc.next())) {
                        System.out.println(customer);
                    }
                    break;
            }
        }
    }
}
