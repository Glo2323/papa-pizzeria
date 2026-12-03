# 🍕 Papa Pizzeria

A simple console-based pizza ordering app built with Java. Choose your pizza size, crust, cheese, sauce, meats, and toppings, add drinks and sides, then check out — a receipt is saved automatically.

> Built as a Pluralsight Java exercise.

## ✨ Features

- Build a custom pizza: size, crust, cheese (with extra), sauce, meats, and toppings
- Add drinks (Small / Medium / Large) and sides (Wings or Garlic Knots)
- See the order total update as you go
- Checkout with confirmation and an automatically saved receipt
- No external dependencies — plain Java + Maven

## 🍽️ Menu (quick look)

| Category | Options |
| --- | --- |
| Pizza sizes | 10" · 12" · 14" |
| Crusts | Parmesan Stuffed Crust · Hand Tossed · Thin Crust |
| Cheeses | Mozzarella (free) · Cheddar · Parmesan · Provolone |
| Sauces | Marinara · Alfredo · BBQ · Buffalo · Garlic Parmesan (free) |
| Meats | Chicken · Bacon · Steak · Sausage · Pepperoni |
| Toppings | Jalapeños · Onions · Banana Peppers · Diced Tomatoes · Black Olives · Mushrooms · Pineapple · Green Peppers · Spinach |
| Drinks | Coke · Sprite · Fanta Orange · Lemonade · Water |
| Sides | Wings · Garlic Knots |

## 🛠️ Tech Stack

- **Java 17**
- **Maven**
- Console UI using `Scanner`

## 📁 Project Structure
src/main/java/com/pluralsight ├── PizzaShopApp.java # entry point ├── models/ # Pizza, Order, Topping, Meat, Sauce, ... ├── ui/ # HomeScreen, PizzaScreen, OrderScreen, ... └── utils/ # Input, ReceiptWriter

## 🚀 Getting Started

### Prerequisites

- JDK 17 or newer
- Maven (optional if you run from an IDE)

### Run in IntelliJ IDEA

1. Open the project.
2. Open `src/main/java/com/pluralsight/PizzaShopApp.java`.
3. Right-click → **Run 'PizzaShopApp.main()'**.

### Run from the command line

```bash
mvn compile
java -cp target/classes com.pluralsight.PizzaShopApp
