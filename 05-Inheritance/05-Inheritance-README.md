# Topic 5: Inheritance

## Programs
- **School Coop Item (Inheritance)**: four files that work together.
  - `CoopItem.java`: the parent class with private `name` and `price`, a constructor, getters, a `setPrice` that only accepts a price above 0, and `showInfo()`.
  - `Uniform.java`: `extends CoopItem`, adds a private `size`, calls `super(name, price)`, accepts only S, M, L or XL, and overrides `showInfo()`.
  - `Book.java`: `extends CoopItem`, adds a private `author`, calls `super(name, price)`, and overrides `showInfo()`.
  - `Esperanza.java`: the test program that creates a `Uniform` and a `Book` and prints their details.

## Sample Run

**School Coop Item (Inheritance)**

Input:
```
PE Shirt
280
M
Noli Me Tangere
195
Jose Rizal
XXL
210
```

Output:
```
PE Shirt and Noli Me Tangere are sold at the coop.

Item: PE Shirt
Price: P280.00
Size: M

Item: Noli Me Tangere
Price: P195.00
Author: Jose Rizal

Invalid size: XXL. Only S, M, L, or XL is allowed.
Size is now: M
Book price is now: P210.00
Uniform extends CoopItem: true
Book extends CoopItem: true
All fields private: true
Name and price only in CoopItem: true
```
