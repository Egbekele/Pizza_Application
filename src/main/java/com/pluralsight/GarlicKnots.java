package com.pluralsight;

public class GarlicKnots implements OrderItem {
    // how much the garlic knots cost
    private static final double Cost = 1.50;

    public double getPrice () {
        return Cost;
    }

    public String getDescription(){
        return String.format("Garlic Knots $%.2f", Cost);
    }
}
