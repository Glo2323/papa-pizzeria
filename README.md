# 🍕 Papa Pizzeria

A console ordering app for Papa Pizzeria, written in Java. Customers can build their own pizza or pick a signature pizza, add drinks and sides, and check out. Each completed order is saved as a receipt file.

## Features

- **Build your own pizza:** choose size, crust, cheese, sauce, meats, and toppings.
- **Signature pizzas:** Hawaiian, Ultimate Pepperoni, and Simple Cheese, with the option to customize them.
- **Customize a signature pizza:** add or remove meats and toppings. The price changes by the menu price of each item.
- **Drinks and sides:** choose a drink size and flavor, and add wings or garlic knots.
- **Running total:** the New Order screen always shows the current total in a box.
- **Checkout:** see every item and the total, confirm the order, and save a receipt.
- **Receipts:** saved to the `receipts` folder with a date and time in the file name.
- **Terminal look:** a red PAPA PIZZERIA banner, yellow box borders and titles, white options, and a countdown with a 🔔 Ding! when the order is ready.

## Menu and Prices

### Pizza size and crust

| Size | Base price |
|------|-----------|
| 10"  | $5.50 |
| 12"  | $7.00 |
| 14"  | $8.50 |

Crusts: Parmesan Stuffed Crust, Hand Tossed, Thin Crust.

### Cheese

Mozzarella is free. Cheddar, Parmesan, and Provolone are charged by size:

| Size | Price | Extra |
|------|-------|-------|
| 10"  | $0.75 | +$0.05 |
| 12"  | $1.50 | +$1.00 |
| 14"  | $2.25 | +$1.50 |

### Sauce

Marinara, Alfredo, BBQ, Buffalo, and Garlic Parmesan. Sauce is free.

### Meats

Chicken, Bacon, Steak, Sausage, Pepperoni, and Ham. Each meat is charged by size, and extra costs more:

| Size | Price | Extra |
|------|-------|-------|
| 10"  | $1.00 | +$0.05 |
| 12"  | $2.00 | +$1.00 |
| 14"  | $3.00 | +$1.50 |

### Toppings

Jalapeno Peppers, Onions, Banana Peppers, Diced Tomatoes, Black Olives, Mushrooms, Pineapple, Green Peppers, and Spinach. Toppings are free.

### Signature pizzas

| Pizza | Price | Comes with |
|-------|-------|-----------|
| Hawaiian | $10 | Bacon, Ham, Pineapple, Mozzarella, Marinara |
| Ultimate Pepperoni | $9 | Extra Pepperoni, Mozzarella, Marinara |
| Simple Cheese | $6 | Mozzarella, Marinara |

Signature pizzas have one price for any size. Adding a meat adds its menu price, and removing a meat subtracts its menu price.

### Drinks

| Size | Price |
|------|-------|
| Small | $2.00 |
| Medium | $2.50 |
| Large | $3.00 |

Flavors: Coke, Sprite, Fanta Orange, Lemonade, Water.

### Sides

Wings (flavors: Buffalo, BBQ, Garlic Parmesan, Hot Honey) and Garlic Knots. Sides are free.

## How to Run

1. Install **Java 17** (the project is set up for Corretto 17).
2. Open the project in IntelliJ IDEA, or any Java IDE.
3. Run `com.pluralsight.PizzaShopApp`.
4. Pick a number from each menu. Yes/no questions take `yes` or `no`.

For the best colors, run the app in **Windows Terminal** or **PowerShell**.

## Project Structure

```
src/main/java/com/pluralsight/
├── PizzaShopApp.java          # Starts the app
├── models/                    # Order, pizza, and item classes
│   ├── Cheese.java
│   ├── Drinks.java
│   ├── GarlicKnots.java
│   ├── Meat.java
│   ├── Order.java
│   ├── Pizza.java
│   ├── RegularTopping.java
│   ├── Sauce.java
│   ├── Sides.java
│   ├── SignaturePizza.java
│   ├── Topping.java
│   └── Wings.java
├── ui/                        # Screens shown to the user
│   ├── Banner.java            # PAPA PIZZERIA banner
│   ├── CustomizeScreen.java   # Add or remove items on a signature pizza
│   ├── HomeScreen.java        # Start menu and New Order menu
│   ├── OrderScreen.java       # Checkout, receipt, and countdown
│   ├── PizzaScreen.java       # Size, crust, cheese, and sauce
│   ├── SidesScreen.java       # Sides and drinks
│   ├── SignatureScreen.java   # Signature pizza choice
│   └── ToppingScreen.java     # Meats and toppings
└── utils/                     # Helpers
    ├── Colors.java            # Terminal color codes
    ├── Input.java             # Reading input and drawing boxed menus
    └── ReceiptWriter.java     # Saves receipts
```

## Receipts

When an order is placed, a receipt is saved in the `receipts` folder inside the project. It lists every pizza, drink, and side, the total, and a thank-you message.
