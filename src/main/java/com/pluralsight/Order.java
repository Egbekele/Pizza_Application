package com.pluralsight;
import java.util.ArrayList;
import java.util.List;

public class Order{
        // Fields
        private final List<OrderItem> items = new ArrayList<>();
        private Customer customer;

        // Customer getter and setter
        public void setCustomer(Customer customer) {
            this.customer = customer;
        }

        public Customer getCustomer() {
            return customer;
        }

        // Adds a pizza, drink or garlic knots.
        // New items go at the end of the list, so the newest shows last.
        public void addItem(OrderItem item) {
            items.add(item);
        }

        public List<OrderItem> getItems() {
            return List.copyOf(items);
        }

        // Adds up the price of every item
        public double getTotal() {
            double total = 0;
            for (OrderItem item : items) {
                total += item.getPrice();
            }
            return total;
        }

        // Rule: an order with 0 pizzas must have garlic knots or a drink.
        public boolean isValid() {
            if (items.isEmpty()) {
                return false;
            }

            boolean hasPizza = false;
            boolean hasDrinkOrKnots = false;

            for (OrderItem item : items) {
                if (item instanceof Pizza) {
                    hasPizza = true;
                }
                if (item instanceof Drinks || item instanceof GarlicKnots) {
                    hasDrinkOrKnots = true;
                }
            }

            return hasPizza || hasDrinkOrKnots;
        }

        // Everything on the order, for the checkout screen and the receipt
        public String getDetails() {
            StringBuilder sb = new StringBuilder();

            if (customer != null) {
                sb.append("Customer: ").append(customer).append("\n\n");
            }

            int number = 1;
            for (OrderItem item : items) {
                sb.append(number).append(") ").append(item.getDescription()).append("\n");
                number++;
            }

            sb.append(String.format("%nTOTAL: $%.2f", getTotal()));
            return sb.toString();
        }
    }
