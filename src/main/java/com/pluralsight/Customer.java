package com.pluralsight;

public class Customer {
    private final String name;
    private final String info;

    // Constructors
    public Customer (String name, String info){
        this.name = name;
        this.info = info;
    }

    // getters
    public String getName(){
        return name;
    }

    public String getInfo(){
        return info;
    }

    @Override
    public String toString() {
        return name + " (" + info + ")";
    }


}
