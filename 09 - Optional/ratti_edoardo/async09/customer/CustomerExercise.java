package async09.customer;

import java.util.List;
import java.util.Optional;

public class CustomerExercise {
    private static final List<Customer> customers = List.of(
            new Customer("Alice", 25,
                    Optional.of(new Contact(Optional.of("alice@example.com"), "+41 79 123 45 67"))),
            new Customer("Bob", 16,
                    Optional.of(new Contact(Optional.empty(), "+41 79 987 65 43"))),
            new Customer("Charlie", 30, Optional.empty()));

    static Optional<String> getCustomerName(String name) {
        Optional<Customer> optionalCustomer = findCustomerByName(name);
        return optionalCustomer.map(Customer::name);
    }

    static Optional<Customer> findAdultCustomer(String name) {
        Optional<Customer> optionalCustomer = findCustomerByName(name);
        return optionalCustomer.filter(customer -> customer.age() >= 18);
    }

    static Optional<String> getCustomerEmail(String name) {
        Optional<Customer> optionalCustomer = findCustomerByName(name);
        return findCustomerByName(name)
                .flatMap(Customer::contact)
                .flatMap(Contact::email);
    }

    static void printGreeting(String name) {
        Optional<Customer> optionalCustomer = findCustomerByName(name);
        optionalCustomer
                .map(Customer::name)
                .ifPresentOrElse(
                        customerName -> System.out.printf("Hello, %s!%n", customerName),
                        () -> System.out.println("Hello, guest!"));
    }

    public static void main(String[] args) {
        // Customer information
        System.out.println("Customer information:");
        System.out.println(getCustomerName("Alice"));
        System.out.println(getCustomerName("David"));

        // Customer eligibility
        System.out.println("\nCustomer eligibility:");
        System.out.println(findAdultCustomer("Alice"));
        System.out.println(findAdultCustomer("Bob"));

        // Contact information
        System.out.println("\nContact information:");
        System.out.println(getCustomerEmail("Alice"));
        System.out.println(getCustomerEmail("Bob"));
        System.out.println(getCustomerEmail("Charlie"));
        System.out.println(getCustomerEmail("David"));

        // Customer greetings
        System.out.println("\nCustomer greetings:");
        printGreeting("Alice");
        printGreeting("David");
    }

    // Support classes and methods - Do not change
    static Optional<Customer> findCustomerByName(String name) {
        for (Customer customer : customers) {
            if (customer.name().equalsIgnoreCase(name)) {
                return Optional.of(customer);
            }
        }
        return Optional.empty();
    }

    record Customer(
            String name,
            int age,
            Optional<Contact> contact
    ) {
    }

    record Contact(
            Optional<String> email,
            String phoneNumber
    ) {
    }
}
