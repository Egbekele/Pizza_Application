package com.pluralsight;

import java.util.ArrayList;
import java.util.List;

public class Pizza implements OrderItem {

    // Sizes
    public enum Size {

        Personal("Personal 8 inch", 8.50),
        Medium("Medium 12 inch", 12.00),
        Large("Large 16 inch", 16.50);

        // Fixed variables that hold the values
        private final String label;
        private final double price;

        // Constructor
        Size(String label, double price) {
            this.label = label;
            this.price = price;
        }

        // getters
        public String getLabel() {
            return label;
        }

        public double getPrice() {
            return price;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    // Crust
    public enum Crust {
        Thin, Regular, Thick, Cauliflower
    }

    // Fields
    private Size size;
    private Crust crust;
    private boolean stuffedCrust;
    private final List<Topping> toppings = new ArrayList<>();

    // Constructor for the fields
    public Pizza(Size size, Crust crust, boolean stuffedCrust) {
        this.size = size;
        this.crust = crust;
        this.stuffedCrust = stuffedCrust;
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    // ignore casing
    public void removeTopping(String name) {
        toppings.removeIf(t -> t.getName().equalsIgnoreCase(name));
    }

    // getters
    public Size getSize() {
        return size;
    }

    public Crust getCrust() {
        return crust;
    }

    public boolean isStuffedCrust() {
        return stuffedCrust;
    }

    public List<Topping> getToppings() {
        return toppings;
    }

    // setters
    public void setSize(Size size) {
        this.size = size;
    }

    public void setCrust(Crust crust) {
        this.crust = crust;
    }

    public void setStuffedCrust(boolean stuffedCrust) {
        this.stuffedCrust = stuffedCrust;
    }

    @Override
    public double getPrice() {
        double total = size.getPrice();
        for (Topping topping : toppings) {
            total += topping.getPrice(size);
        }
        return total;
    }

    // Toppings of one type as a whole
    private String listOf(Topping.Type type) {
        List<String> names = new ArrayList<>();
        for (Topping t : toppings) {
            if (t.getType() == type) {
                names.add(t.toString());
            }
        }
        return names.isEmpty() ? "none" : String.join(", ", names);
    }

    @Override
    public String getDescription() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%s Pizza - %s crust%s  $%.2f%n",
                size, crust, stuffedCrust ? " (stuffed)" : "", getPrice()));
        sb.append("    Meats:    ").append(listOf(Topping.Type.MEAT)).append("\n");
        sb.append("    Cheeses:  ").append(listOf(Topping.Type.CHEESE)).append("\n");
        sb.append("    Toppings: ").append(listOf(Topping.Type.REGULAR)).append("\n");
        sb.append("    Sauces:   ").append(listOf(Topping.Type.SAUCE)).append("\n");
        sb.append("    Sides:    ").append(listOf(Topping.Type.SIDE));
        return sb.toString();
    }
}
