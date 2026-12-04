# 🍕 PIZZA-licious: Pizza Shop Point of Sale

A Java command-line **point of sale (POS) app** for PIZZA-licious, a custom pizza shop. The shop used to take every order on paper. This app lets a customer build their own pizzas, add drinks and garlic knots, check the order and the total, and get a receipt saved automatically.

> Capstone 2 · Year Up United · Software Track
> Built with **Java**, **IntelliJ IDEA** and **GitHub**

---

## ✨ Features

- **Build a custom pizza**, one at a time
  - 3 sizes: Personal 8", Medium 12", Large 16"
  - 4 crusts: Thin, Regular, Thick, Cauliflower
  - Toppings by type: **meats** and **cheeses** (premium), plus **other toppings**, **sauces** and **sides** (included)
  - **Extra** of any topping
  - **Stuffed crust** (yes/no)
- **Add drinks** (Small, Medium, Large, with a flavor) and **garlic knots**
- **Order with 0 or more pizzas**. An order with no pizza must have a drink or garlic knots.
- **The newest item shows last** on the order screen
- **Checkout** shows every item, every topping and the total, so the customer can confirm or cancel
- **A receipt for every order**, saved in `receipts/` and named by the date and time it was placed (`yyyyMMdd-HHmmss.txt`)
- **Customer info**: name and phone or email, printed on the receipt
- **Input that never crashes the app**: letters, blanks and out-of-range numbers are caught, and the app asks again

---

## 🖥️ Screens

```
===== Welcome to PIZZA-licious =====
1) New Order
0) Exit
```

```
===== Your Order =====
1) Add Pizza
2) Add Drink
3) Add Garlic Knots
4) Checkout
0) Cancel Order
```

**Add Pizza** walks through: Crust → Size → Meats → Cheeses → Other toppings → Sauces → Sides → Stuffed crust?

**Checkout** shows the full order and total:
- `1) Confirm` saves the receipt and goes back to the home screen
- `0) Cancel` deletes the order and goes back to the home screen

---

## 🧾 Sample receipt

`receipts/20261204-025433.txt`

```
===== PIZZA-licious =====
Order placed: 12/04/2026 02:54 AM

Customer: Elyana (555-1234)

1) Large 16 inch Pizza - Thin crust  $23.25
    Meats:    Pepperoni (extra)
    Cheeses:  Mozzarella
    Toppings: none
    Sauces:   Marinara
    Sides:    none
2) Medium Cola Drink $2.50
3) Garlic Knots $1.50

TOTAL: $27.25
```

---

## 🗺️ Class diagram

```mermaid
classDiagram
  direction TB
  class Main {
    +main(String[] args)
  }
  class Screen {
    -Scanner scanner
    -Order order
    +homeScreen()
    -orderScreen()
    -addPizza()
    -addDrink()
    -addGarlicKnots()
    -checkout() boolean
  }
  class Order {
    -List~OrderItem~ items
    -Customer customer
    +addItem(OrderItem)
    +getTotal() double
    +isValid() boolean
    +getDetails() String
  }
  class Customer {
    -String name
    -String info
  }
  class ReceiptWriter {
    +saveReceipt(Order) String
  }
  class OrderItem {
    <<interface>>
    +getPrice() double
    +getDescription() String
  }
  class Pizza {
    -Size size
    -Crust crust
    -boolean stuffedCrust
    -List~Topping~ toppings
    +addTopping(Topping)
    +getPrice() double
  }
  class Size {
    <<enum - inside Pizza>>
    Personal 8.50
    Medium 12.00
    Large 16.50
  }
  class Crust {
    <<enum - inside Pizza>>
    Thin
    Regular
    Thick
    Cauliflower
  }
  class Topping {
    -String name
    -Type type
    -boolean extra
    +getPrice(Size) double
  }
  class Type {
    <<enum - inside Topping>>
    MEAT
    CHEESE
    REGULAR
    SAUCE
    SIDE
  }
  class Drinks {
    -DrinkSize size
    -String flavor
    +getPrice() double
  }
  class DrinkSize {
    <<enum - inside Drinks>>
    Small 2.00
    Medium 2.50
    Large 3.00
  }
  class GarlicKnots {
    +getPrice() 1.50
  }

  Main --> Screen : starts
  Screen --> Order : builds
  Screen --> ReceiptWriter : uses
  Order --> Customer : has
  Order o-- OrderItem : holds 0..*
  OrderItem <|.. Pizza
  OrderItem <|.. Drinks
  OrderItem <|.. GarlicKnots
  Pizza *-- Size
  Pizza *-- Crust
  Pizza o-- Topping : 0..*
  Topping *-- Type
  Drinks *-- DrinkSize
```

**How to read it:**
- Dashed arrows with a hollow triangle mean **implements**: Pizza, Drinks and GarlicKnots all implement the `OrderItem` interface.
- A hollow diamond means **holds a list of**: an Order holds items, and a Pizza holds toppings.
- A filled diamond means **made of**: each Pizza has one Size and one Crust.

---

## 📁 Project structure

```
src/main/java/com/pluralsight/
├── Main.java            Starts the app
├── Screen.java          Every menu; the only class with a Scanner
├── Order.java           Holds the items and customer, adds up the total
├── OrderItem.java       Interface: getPrice() and getDescription()
├── Pizza.java           Size and Crust enums, stuffed crust, toppings
├── Topping.java         One topping; its Type enum sets the price by size
├── Drinks.java          DrinkSize enum and flavor
├── GarlicKnots.java     Always $1.50
├── Customer.java        Name and phone or email
└── ReceiptWriter.java   The only class that saves receipt files
```

---

## 💲 Prices

| Pizza | Personal 8" | Medium 12" | Large 16" |
|---|---|---|---|
| Base (any crust) | $8.50 | $12.00 | $16.50 |
| Meat | $1.00 | $2.00 | $3.00 |
| Extra meat | +$0.50 | +$1.00 | +$1.50 |
| Cheese | $0.75 | $1.50 | $2.25 |
| Extra cheese | +$0.30 | +$0.60 | +$0.90 |
| Other toppings, sauces, sides | Included | Included | Included |

| Other products | Small | Medium | Large |
|---|---|---|---|
| Drinks | $2.00 | $2.50 | $3.00 |
| Garlic Knots | $1.50 | | |

---

## ⭐ Code I'm proud of

`saveReceipt()` in **ReceiptWriter** gives every order its own file:

```java
public String saveReceipt(Order order) {
    new File(FOLDER).mkdirs();                        // makes the receipts folder the first time
    LocalDateTime placedAt = LocalDateTime.now();     // the moment the customer confirms
    String fileName = placedAt.format(FILE_NAME) + ".txt";   // e.g. 20261204-025433.txt

    try (FileWriter writer = new FileWriter(FOLDER + "/" + fileName)) {
        writer.write("===== PIZZA-licious =====\n");
        writer.write("Order placed: " + placedAt.format(PRINTED) + "\n\n");
        writer.write(order.getDetails() + "\n");
        return fileName;
    } catch (IOException e) {
        System.out.println("Could not save receipt: " + e.getMessage());
        return null;
    }
}
```

- Each file name comes from the date and time, so no receipt overwrites another.
- `try` with resources closes the file automatically.
- If saving fails, `catch` shows a message instead of crashing the app.
- It writes `order.getDetails()`, so the receipt matches exactly what the customer saw at checkout.

---

## ▶️ How to run

**In IntelliJ IDEA**
1. Clone the repo:
   ```bash
   git clone https://github.com/Egbekele/Pizza_Application.git
   ```
2. Open the folder in IntelliJ.
3. Open `src/main/java/com/pluralsight/Main.java` and click the green ▶ next to `main`.
4. Receipts appear in the `receipts/` folder in the project root.

**From the terminal**
```bash
javac -d out src/main/java/com/pluralsight/*.java
java -cp out com.pluralsight.Main
```

Requires **Java 17 or newer**.

---

## 🧠 What I learned

- **Draw the diagram first.** The classes and arrows became my plan.
- **Use an enum for one choice and a boolean for yes/no.** Crust is an enum; stuffed crust is a boolean.
- **Interfaces keep things simple.** One `List<OrderItem>` holds pizzas, drinks and garlic knots.
- **Read the error.** "Cannot find symbol" names exactly which class or method is missing.
- **Build bottom up.** I tested each class before building the screens.

---

## 🔮 If I had more time

- **Signature pizzas** (Margherita, Veggie) that extend `Pizza` and can be customized
- **Removing a topping** from a pizza before checkout
- **Editing or removing an item** from the order

---

**Elyana Bekele** · Year Up United
