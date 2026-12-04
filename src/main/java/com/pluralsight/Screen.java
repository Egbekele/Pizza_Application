package com.pluralsight;

import java.util.Scanner;

public class Screen {
    private static final String[] MEATS = {"Pepperoni", "Sausage", "Ham", "Bacon", "Chicken", "Meatball"};
    private static final String[] CHEESES = {"Mozzarella", "Parmesan", "Ricotta", "Goat Cheese", "Feta"};
    private static final String[] REGULAR_TOPPINGS = {"Onions", "Mushrooms", "Bell Peppers", "Olives",
            "Tomatoes", "Spinach", "Basil", "Pineapple", "Anchovies"};
    private static final String[] SAUCES = {"Marinara", "Alfredo", "Pesto", "BBQ", "Buffalo", "Olive Oil"};
    private static final String[] SIDES = {"Red Pepper", "Parmesan"};
    private static final String[] DRINK_FLAVORS = {"Cola", "Lemonade", "Iced Tea", "Root Beer", "Water"};

    private final Scanner scanner = new Scanner(System.in);
    private final Receipt receiptWriter = new Receipt();
    private Order order;

    // ---------- Home Screen ----------
    public void homeScreen() {
        while (true) {
            System.out.println("\n===== Welcome to PIZZA-licious =====");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            int choice = readNumber("Choose an option: ", 0, 1);

            if (choice == 1) {
                order = new Order();
                String name = readText("Name for the order: ");
                String info = readText("Phone or email: ");
                order.setCustomer(new Customer(name, info));
                orderScreen();
            } else {
                System.out.println("Goodbye!");
                return;
            }
        }
    }

    // ---------- Order Screen ----------
    private void orderScreen() {
        while (true) {
            System.out.println("\n===== Your Order =====");
            if (order.getItems().isEmpty()) {
                System.out.println("(nothing yet)");
            } else {
                System.out.println(order.getDetails());
            }
            System.out.println("\n1) Add Pizza");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Garlic Knots");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            int choice = readNumber("Choose an option: ", 0, 4);

            switch (choice) {
                case 1 -> addPizza();
                case 2 -> addDrink();
                case 3 -> addGarlicKnots();
                case 4 -> {
                    // checkout() returns true when the order is finished (confirmed or cancelled)
                    if (checkout()) return;
                }
                case 0 -> {
                    System.out.println("Order cancelled.");
                    order = null;
                    return;
                }
            }
        }
    }

    // ---------- Add Pizza ----------
    private void addPizza() {
        System.out.println("\n--- Build Your Pizza ---");
        Pizza.Crust crust = chooseFrom("Select your crust:", Pizza.Crust.values());
        Pizza.Size size = chooseFrom("Pizza size:", Pizza.Size.values());
        Pizza pizza = new Pizza(size, crust, false);   // stuffed crust is asked at the end

        addToppings(pizza, "Meats (premium)", MEATS, Topping.Type.MEAT);
        addToppings(pizza, "Cheeses (premium)", CHEESES, Topping.Type.CHEESE);
        addToppings(pizza, "Other toppings (included)", REGULAR_TOPPINGS, Topping.Type.REGULAR);
        addToppings(pizza, "Sauces (included)", SAUCES, Topping.Type.SAUCE);
        addToppings(pizza, "Sides (included)", SIDES, Topping.Type.SIDE);

        pizza.setStuffedCrust(askYesNo("Would you like the pizza with stuffed crust? (y/n): "));

        order.addItem(pizza);
        System.out.println("Pizza added!");
    }

    // Lets the user pick toppings of one type, one at a time, until they enter 0.
    private void addToppings(Pizza pizza, String heading, String[] options, Topping.Type type) {
        while (true) {
            System.out.println("\n" + heading + ":");
            for (int i = 0; i < options.length; i++) {
                System.out.println((i + 1) + ") " + options[i]);
            }
            System.out.println("0) Done");
            int choice = readNumber("Add a topping: ", 0, options.length);
            if (choice == 0) return;

            String name = options[choice - 1];
            boolean extra = askYesNo("Extra " + name + "? (y/n): ");
            pizza.addTopping(new Topping(name, type, extra));
            System.out.println(name + " added.");
        }
    }

    // ---------- Add Drink ----------
    private void addDrink() {
        Drinks.DrinkSize size = chooseFrom("Drink size:", Drinks.DrinkSize.values());
        String flavor = chooseFrom("Flavor:", DRINK_FLAVORS);
        order.addItem(new Drinks(size, flavor));
        System.out.println("Drink added!");
    }

    // ---------- Add Garlic Knots ----------
    private void addGarlicKnots() {
        order.addItem(new GarlicKnots());
        System.out.println("Garlic knots added!");
    }

    // ---------- Checkout ----------
    // Returns true if the order is done (confirmed or cancelled), false to go back to the order screen.
    private boolean checkout() {
        if (!order.isValid()) {
            System.out.println("Your order is empty. Add a pizza, a drink or garlic knots first.");
            return false;
        }

        System.out.println("\n===== Checkout =====");
        System.out.println(order.getDetails());
        System.out.println("\n1) Confirm");
        System.out.println("0) Cancel");
        int choice = readNumber("Choose an option: ", 0, 1);

        if (choice == 1) {
            String file = receiptWriter.saveReceipt(order);
            if (file != null) {
                System.out.println("Thank you! Receipt saved as receipts/" + file);
            }
        } else {
            System.out.println("Order cancelled.");
        }
        order = null;
        return true;
    }

    // ---------- Input helpers ----------

    // Prints a numbered menu of any array (enum values or strings) and returns the user's pick.
    private <T> T chooseFrom(String heading, T[] options) {
        System.out.println("\n" + heading);
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ") " + options[i]);
        }
        int choice = readNumber("Choose: ", 1, options.length);
        return options[choice - 1];
    }

    // Keeps asking until the user types a whole number between min and max.
    private int readNumber(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int number = Integer.parseInt(input);
                if (number >= min && number <= max) {
                    return number;
                }
            } catch (NumberFormatException e) {
                // falls through to the message below
            }
            System.out.println("Please enter a number from " + min + " to " + max + ".");
        }
    }

    // Keeps asking until the user types something (not blank).
    private String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) return input;
            System.out.println("This can't be blank.");
        }
    }

    private boolean askYesNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("y") || input.equals("yes")) return true;
            if (input.equals("n") || input.equals("no")) return false;
            System.out.println("Please type y or n.");
        }
    }
}