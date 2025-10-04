package main;

import model.Customer;

public class Main {
    public static void main(String[] args) {
        //Масив об'єктів
        Customer[] customers = {
                new Customer(1, "Степаненко", "Іван", "Іванович", "Київ", "1234567890123456", 2500.50),
                new Customer(2, "Петренко", "Максим", "Петрович", "Львів", "2234567890123456", -150.75),
                new Customer(3, "Гончаренко", "Іван", "Миколайович", "Одеса", "3234567890123456", 500.00),
                new Customer(4, "Коваленко", "Марія", "Олександрівна", "Харків", "4234567890123456", -20.00),
                new Customer(5, "Гриценко", "Олег", "Андрійович", "Дніпро", "5234567890123456", 10000.00)
        };

        System.out.println("Список покупців з ім'ям Іван:");
        findByFirstName(customers, "Іван");

        System.out.println("\nСписок покупців з номером картки в діапазоні [2000...4000]:");
        findByCardRange(customers, "2000", "4000");

        System.out.println("\nПокупці із заборгованістю:");
        findWithDebt(customers);
    }

    // a) список покупців із вказаним іменем
    public static void findByFirstName(Customer[] customers, String name) {
        for (Customer c : customers) {
            if (c.getFirstName().equalsIgnoreCase(name)) {
                System.out.println(c);
            }
        }
    }

    // b) список покупців із номером картки в заданому інтервалі (по перших цифрах)
    public static void findByCardRange(Customer[] customers, String from, String to) {
        for (Customer c : customers) {
            String cardStart = c.getCreditCardNumber().substring(0, 4);
            if (cardStart.compareTo(from) >= 0 && cardStart.compareTo(to) <= 0) {
                System.out.println(c);
            }
        }
    }

    // c) кількість та список покупців із заборгованістю
    public static void findWithDebt(Customer[] customers) {
        int count = 0;
        for (Customer c : customers) {
            if (c.getBalance() < 0) {
                System.out.println(c);
                count++;
            }
        }
        System.out.println("Кількість боржників: " + count);
    }
}

