# Papa Pizzeria UML

## Models

```mermaid
classDiagram
    direction TB

    class Topping {
        -String name
        -boolean extra
        +Topping(String name, boolean extra)
        +isExtra() boolean
        +setExtra(boolean extra)
        +getName() String
        +setName(String name)
        +getPrice() BigDecimal
        +toString() String
    }

    class Meat {
        -BigDecimal basePrice
        -BigDecimal extraPrice
        +getBasePrice() BigDecimal
        +getMiddlePrice() BigDecimal
        +getLargePrice() BigDecimal
    }

    class Cheese {
        -BigDecimal basePrice
        -BigDecimal extraPrice
        -boolean extraCheese
        +getBasePrice() BigDecimal
        +getMiddlePrice() BigDecimal
        +getLargePrice() BigDecimal
        -addExtra() BigDecimal
    }

    class Sauce {
        -boolean included
        +isIncluded() boolean
        +setIncluded(boolean included)
        +getPrice() BigDecimal
    }

    class RegularTopping {
        -boolean included
        +isIncluded() boolean
        +setIncluded(boolean included)
    }

    class Sides {
        -String name
        +getName() String
        +setName(String name)
        +toString() String
    }

    class Wings {
        -int countOfWings
    }

    class GarlicKnots {
    }

    class Drinks {
        -String flavors
        -String size
        +getFlavors() String
        +setFlavors(String flavors)
        +getSize() String
        +setSize(String size)
        +getPrice() BigDecimal
        +toString() String
    }

    class Pizza {
        -String typeCrust
        -int size
        -List~Topping~ toppings
        -BigDecimal price
        -List~Meat~ meats
        -Cheese cheese
        -Sauce sauce
        +getTypeCrust() String
        +getSize() int
        +getToppings() List~Topping~
        +getMeats() List~Meat~
        +getCheese() Cheese
        +setCheese(Cheese cheese)
        +getSauce() Sauce
        +setSauce(Sauce sauce)
        +getPrice() BigDecimal
        +setPrice(BigDecimal price)
        +addMeat(Meat meat)
        +addTopping(Topping topping)
        #meatCost(List~Meat~ list) BigDecimal
        +toString() String
    }

    class SignaturePizza {
        -String name
        -BigDecimal fixedPrice
        -List~Meat~ defaultMeats
        +getName() String
        +getPrice() BigDecimal
    }

    class Order {
        -List~Pizza~ pizzas
        -List~Drinks~ drinks
        -List~Sides~ sides
        -BigDecimal total
        +getPizzas() List~Pizza~
        +getDrinks() List~Drinks~
        +getSides() List~Sides~
        +addPizza(Pizza pizza)
        +addDrink(Drinks drink)
        +addSide(Sides side)
        +clear()
        +getDetails() List~String~
        +getTotal() BigDecimal
    }

    Topping <|-- Meat
    Topping <|-- Cheese
    Topping <|-- Sauce
    Topping <|-- RegularTopping
    Sides <|-- Wings
    Sides <|-- GarlicKnots
    Pizza <|-- SignaturePizza

    Pizza *-- Cheese : has
    Pizza *-- Sauce : has
    Pizza o-- "0..*" Meat : meats
    Pizza o-- "0..*" Topping : toppings
    Order *-- "0..*" Pizza : pizzas
    Order *-- "0..*" Drinks : drinks
    Order *-- "0..*" Sides : sides
```

## Screens and Utilities

```mermaid
classDiagram
    direction TB

    class PizzaShopApp {
        +main(String[] args)$
    }

    class HomeScreen {
        -Order order$
        +displayWelcome()$
        +addPizza()$
        +addDrink()$
        +addSides()$
        +startNewOrder()$
        +menuScreen()$
    }

    class PizzaScreen {
        -Cheese selectedCheese$
        -Sauce selectedSauce$
        +pizzaSize() int$
        +typeOfCrust() String$
        +cheese() Cheese$
        +getSelectedCheese() Cheese$
        +sauce() Sauce$
        +getSelectedSauce() Sauce$
    }

    class ToppingScreen {
        +addSelectedMeat() List~Meat~$
        +addSelectedToppings() List~Topping~$
    }

    class SidesScreen {
        +addingSides() List~String~$
        +drinkSize() String$
        +drinkFlavor() String$
    }

    class SignatureScreen {
        +chooseSignature() SignaturePizza$
        -build(int choice, int size, String crust) SignaturePizza$
    }

    class CustomizeScreen {
        +customize(Pizza pizza)$
        -addMeats(Pizza pizza)$
        -addToppings(Pizza pizza)$
        -removeMeat(Pizza pizza)$
        -removeTopping(Pizza pizza)$
    }

    class OrderScreen {
        +checkout(Order order) boolean$
        -waitForKitchen()$
        -pause(int millis)$
    }

    class Banner {
        +show()$
    }

    class Input {
        +readLine() String$
        +readInt() int$
        +readYesNo() boolean$
        +readChoice(int min, int max) int$
        +printMenu(String title, String... options)$
        +printMenuWithZero(String title, String zeroLabel, String... options)$
        +printBox(String... lines)$
    }

    class Colors {
        +RESET$ String
        +RED$ String
        +GREEN$ String
        +YELLOW$ String
        +WHITE$ String
    }

    class ReceiptWriter {
        +save(Order order) Path$
    }

    PizzaShopApp ..> HomeScreen : starts
    HomeScreen ..> Banner
    HomeScreen ..> PizzaScreen
    HomeScreen ..> ToppingScreen
    HomeScreen ..> SignatureScreen
    HomeScreen ..> CustomizeScreen
    HomeScreen ..> SidesScreen
    HomeScreen ..> OrderScreen
    HomeScreen ..> Input
    SignatureScreen ..> PizzaScreen
    SignatureScreen ..> SignaturePizza
    CustomizeScreen ..> ToppingScreen
    OrderScreen ..> ReceiptWriter
    OrderScreen ..> Input
    ReceiptWriter ..> Order
    Banner ..> Colors
    Input ..> Colors
    PizzaScreen ..> Input
    ToppingScreen ..> Input
    SidesScreen ..> Input
    SignatureScreen ..> Input
    CustomizeScreen ..> Input
```

## Notes

- `$` marks a static member. Most screen classes only have static methods, since they run as menus.
- Arrows with `..>` show that one class uses another.
- Items in the `Order` and `Pizza` lists are shown with `0..*` to mean "zero or more".
