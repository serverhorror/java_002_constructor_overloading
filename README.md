# Constructor Overloading

## Assignment 02: Garment / Clothing Class and Constructor Overloading

<!-- markdownlint-disable MD033 -->
<details>
<summary>Was bedeutet „garment“?</summary>

„Garment“ bedeutet auf Deutsch „Kleidungsstück“, zum Beispiel ein Hemd oder eine Hose.

</details>
<!-- markdownlint-enable MD033 -->

## Running the Unit Tests

The project includes executable tests for the required fields, constructors, getters,
and setters.

On Windows:

```powershell
.\gradlew.bat test
```

On Unix-like systems:

```shell
./gradlew test
```

The test report is generated in `build/reports/tests/test/index.html`.

## Objective

Understand Java constructor overloading, attribute data types, object initialization, and constructor signature rules.

---

## Part 1: UML Class Design

Complete the class named `Clothing` with seven explicit attributes:

| Attribute Name | Data Type | Description                                                 |
| :------------- | :-------- | :---------------------------------------------------------- |
| `itemType`     | `String`  | Type of garment (e.g., `"Shirt"`, `"Jeans"`)                |
| `size`         | `char`    | Size code (e.g., `'S'`, `'M'`, `'L'`)                       |
| `priceInEuro`  | `int`     | Price rounded to whole euros                                |
| `color`        | `String`  | Color name (e.g., `"Blue"`, `"Red"`)                        |
| `isNew`        | `String`  | Condition state (e.g., `"New"`, `"Used"`)                   |
| `isBoy`        | `boolean` | Target demographic flag (`true` for boy, `false` otherwise) |
| `brand`        | `String`  | Brand name (e.g., `"Nike"`, `"Adidas"`)                     |

---

## Part 2: Constructor Specifications

<!-- markdownlint-disable MD033 -->
<details>
<summary>Constructor Overloading</summary>

Constructor overloading in Java allows a class to have multiple constructors with different parameter lists. This enables the creation of objects in various ways, depending on the available information.

Examples:

```java
public class Clothing {
    private String itemType;
    private char size; // Size code (e.g., 'S', 'M', 'L')

    // Default Constructor
    public Clothing() {
        this.itemType = "Unknown";
        this.size = 'M';
        // ... initialize other fields to default values
    }

    // 1-Parameter Constructor
    public Clothing(String itemType) {
        this.itemType = itemType;
        this.size = 'M';
        // ... initialize other fields to default values
    }
}
```

</details>
<!-- markdownlint-enable MD033 -->

Implement **five distinct constructors** for the `Clothing` class. Each constructor must set unassigned fields to logical default values.

1. **Default Constructor**: `Clothing()`
   - Initializes all fields to default values (e.g., `itemType = "Unknown"`, `size = 'M'`, `priceInEuro = 0`, `color = "Black"`, `isNew = "New"`, `isBoy = false`, `brand = "Generic"`).
2. **1-Parameter Constructor**: `Clothing(String itemType)`
   - Sets `itemType`, initializes other fields to defaults.
3. **2-Parameter Constructor (Size & Color)**: `Clothing(char size, String color)`
   - Sets `size` and `color`, initializes remaining fields.
4. **2-Parameter Constructor (Price & Condition)**: `Clothing(int priceInEuro, String isNew)`
   - Sets `priceInEuro` and `isNew`, initializes remaining fields.
5. **2-Parameter Constructor (Brand & Demographic)**: `Clothing(String brand, boolean isBoy)`
   - Sets `brand` and `isBoy`, initializes remaining fields.

---

## Part 3: Setters and Getters

Implement full getter and setter methods for all 7 attributes:

- `getItemType()`, `setItemType(String itemType)`
- `getSize()`, `setSize(char size)`
- `getPriceInEuro()`, `setPriceInEuro(int priceInEuro)`
- `getColor()`, `setColor(String color)`
- `getIsNew()`, `setIsNew(String isNew)`
- `getIsBoy()`, `setIsBoy(boolean isBoy)`
- `getBrand()`, `setBrand(String brand)`

---

## Part 4: Analysis of Invalid Constructors

Java identifies constructors by their **parameter list signature** (the sequence of parameter data types). Two constructors cannot have identical parameter types in the same order.

### Example 1: Duplicate Parameter Types (`String`)

- Invalid Signature: `public Clothing(String color)`
- Why it fails: The class already has `public Clothing(String itemType)`. Both constructors accept a single `String` argument. Java cannot determine which constructor to call when `new Clothing("Blue")` is executed.

### Example 2: Duplicate Parameter Types (`String`, `boolean`)

- Invalid Signature: `public Clothing(String color, boolean isNew)`
- Why it fails: Constructor 5 already has `public Clothing(String brand, boolean isBoy)`. Both signatures are `(String, boolean)`. Parameter names do not matter to the Java compiler; only the data types and order determine uniqueness.

---

## Part 5: Submissions & Instructions

1. Implement `Clothing.java` inside BlueJ project `Assignment_02`.
2. Create 5 distinct instances on the BlueJ object bench (one per constructor).
3. Inspect each object state in BlueJ.
4. Prepare a documentation file containing the UML diagram, screenshots of object inspector states, and the analysis of invalid constructor signatures.

## Part 6: Java 25 Implementation

<!-- markdownlint-disable MD033 -->
<details>
<summary>Assignment details and reference</summary>

```java
public class Clothing {
    private String itemType;
    private char size;
    private int priceInEuro;
    private String color;
    private String isNew;
    private boolean isBoy;
    private String brand;

    // 1. Default Constructor
    public Clothing() {
        this("T-Shirt", 'M', 20, "Black", "New", false, "Generic");
    }

    // 2. Single Parameter Constructor
    public Clothing(String itemType) {
        this(itemType, 'M', 20, "Black", "New", false, "Generic");
    }

    // 3. Two Parameters: Size and Color
    public Clothing(char size, String color) {
        this("T-Shirt", size, 20, color, "New", false, "Generic");
    }

    // 4. Two Parameters: Price and Condition
    public Clothing(int priceInEuro, String isNew) {
        this("T-Shirt", 'M', priceInEuro, "Black", isNew, false, "Generic");
    }

    // 5. Two Parameters: Brand and Demographic
    public Clothing(String brand, boolean isBoy) {
        this("T-Shirt", 'M', 20, "Black", "New", isBoy, brand);
    }

    // Full Master Constructor
    public Clothing(String itemType, char size, int priceInEuro, String color, String isNew, boolean isBoy, String brand) {
        this.itemType = itemType;
        this.size = size;
        this.priceInEuro = priceInEuro;
        this.color = color;
        this.isNew = isNew;
        this.isBoy = isBoy;
        this.brand = brand;
    }

    // Getters and Setters
    public String getItemType() { return itemType; }
    public void setItemType(String itemType) { this.itemType = itemType; }

    public char getSize() { return size; }
    public void setSize(char size) { this.size = size; }

    public int getPriceInEuro() { return priceInEuro; }
    public void setPriceInEuro(int priceInEuro) { this.priceInEuro = priceInEuro; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public String getIsNew() { return isNew; }
    public void setIsNew(String isNew) { this.isNew = isNew; }

    public boolean getIsBoy() { return isBoy; }
    public void setIsBoy(boolean isBoy) { this.isBoy = isBoy; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public static void main(String[] args) {
        Clothing c1 = new Clothing();
        Clothing c2 = new Clothing("Jacket");
        Clothing c3 = new Clothing('L', "Red");
        Clothing c4 = new Clothing(50, "Used");
        Clothing c5 = new Clothing("Puma", true);

        System.out.println("Created 5 valid Clothing objects.");
    }
}
```

---

</details>
<!-- markdownlint-enable MD033 -->
