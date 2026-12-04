package com.pluralsight;

public class Topping {
        // Toppings
        // prices are for 8", 12", 16"
        public enum Type {
            MEAT(new double[]{1.00, 2.00, 3.00}, new double[]{0.50, 1.00, 1.50}),
            CHEESE(new double[]{0.75, 1.50, 2.25}, new double[]{0.30, 0.60, 0.90}),
            REGULAR(new double[]{0, 0, 0}, new double[]{0, 0, 0}),
            SAUCE(new double[]{0, 0, 0}, new double[]{0, 0, 0}),
            SIDE(new double[]{0, 0, 0}, new double[]{0, 0, 0});

            private final double[] prices;
            private final double[] extraPrices;


            // constructors
            Type(double[] prices, double[] extraPrices) {
                this.prices = prices;
                this.extraPrices = extraPrices;
            }

            // getters
            public double getPrice(Pizza.Size size) {
                return prices[indexOf(size)];
            }

            public double getExtraPrice(Pizza.Size size) {
                return extraPrices[indexOf(size)];
            }

            // explicit mapping — can't silently break if enum order changes
            private static int indexOf(Pizza.Size size) {
                return switch (size) {
                    case Personal -> 0;
                    case Medium   -> 1;
                    case Large    -> 2;
                };
            }
        }

        // ---------- Fields ----------
        private final String name;
        private final Type type;
        private final boolean extra;

        public Topping(String name, Type type, boolean extra) {
            this.name = name;
            this.type = type;
            this.extra = extra;
        }

        // The price depends on the size of the pizza the topping is on.
        public double getPrice(Pizza.Size size) {
            double price = type.getPrice(size);
            if (extra) {
                price += type.getExtraPrice(size);
            }
            return price;
        }

        public String getName() {
            return name;
        }

        public Type getType() {
            return type;
        }

        public boolean isExtra() {
            return extra;
        }

        @Override
        public String toString() {
            return extra ? name + " (extra)" : name;
        }
    }

