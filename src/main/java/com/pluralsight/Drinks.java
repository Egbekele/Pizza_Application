package com.pluralsight;

public class Drinks implements OrderItem {

    // Sizes of Drink
    public enum DrinkSize {
        Small(2.00), Medium(2.50), Large (3.00);

        private final double cost;

        DrinkSize (double cost){
            this.cost = cost;
        }

        public double getCost(){
            return cost;
        }

        @Override
        public String toString(){
            return name().charAt(0) + name().substring(1).toLowerCase();
        }
    }


    // Fields
    private final DrinkSize size;
    private final String flavor;

    public Drinks (DrinkSize size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }


    public double getPrice(){
        return size.getCost();
    }


    @Override
    public String getDescription(){
        return String.format("%s %s Drink $%.2f", size, flavor, getPrice());
    }
}
