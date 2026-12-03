package com.pluralsight;

public class Pizza {

    // Sizes
    public enum Size {

        /*
        try to take out the "Personal and keep it as 8inch
        if you can
         */


        Personal("Personal 8 inch", 8.50),
        Medium ("Medium 12 inch", 12.00),
        Large ("Large 16 inch", 16.50);

        // Fixed variables that holds the values
        private final String label;
        private final double price;

        // Constructor
        Size(String label, double price){
            this.label = label;
            this.price = price;
        }

        // getters
        public String getLabel(){
            return label;
        }
        public double getPrice(){
            return price;
        }

    }

    // Crust
    public enum Crust{
        Thin, Regular, Thick, Cauliflower

    }

    // fields
    private final Size size;
    private final Crust crust;
    private final boolean stuffedCrust;

    // Constructor for the fields
    public Pizza (Size size, Crust crust, boolean stuffedCrust){
        this.size = size;
        this.crust = crust;
        this.stuffedCrust = stuffedCrust;
    }

    // getters
    public Size getSize () {
        return size;
    }

    public Crust getCrust() {
        return crust;
    }

    public boolean isStuffedCrust (){
        return stuffedCrust;
    }
}
