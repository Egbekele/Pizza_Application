package com.pluralsight;

public interface OrderItem {

    // Can go on to an order and be used for any item that has a price and description
    double getPrice();
    String getDescription();
}
