# Keziah Jhade Esperanza: FOOP Portfolio

> Grade 12 Pre-CS learner who is still adapting to Java and keeps putting in the effort to improve.

**School:** Ateneo de Davao University Senior High School

**Course:** Fundamentals of Object-Oriented Programming (Java)

**School Year:** 2026-2027

---

## About Me

Hi! I'm **Keziah**, a Grade 12 Pre-CS learner at Ateneo de Davao University Senior High School. I'm still learning how to code and I'm taking my time to adapt. In college, I hope to take Computer Science and become someone who can write code well.

---

## Contents

- [My Programs](#my-programs)
- [My Journey in Pre-CS](#my-journey-in-pre-cs)
- [What I Learned in Each Topic](#what-i-learned-in-each-topic)
- [Final Reflection](#final-reflection)

---

## My Programs

| Folder | Hurtado tile | What's inside |
|---|---|---|
| [01-Java-Basics](01-Java-Basics) | Topic 1 | Variables, operators, print format, user input, WW1 and ST1 programs |
| [02-Control-Structures](02-Control-Structures) | Topic 2 | If-else, switch, loops, nested loops, WW2 and PT1 |
| [03-Methods-and-Arrays](03-Methods-and-Arrays) | Topic 3 | Methods and one-dimensional arrays |
| [04-Classes-and-Objects](04-Classes-and-Objects) | Topic 4 | Classes, objects, constructors, encapsulation |
| [05-Inheritance](05-Inheritance) | Topic 5 | Extends, super, overriding |

---

## My Journey in Pre-CS

### Before and after
Before this strand, I thought programming was just typing code and doing fun, techy stuff.
Now, programming for me is difficult, because you have to understand the problem and think about it carefully before you write anything. I also learned that you have to practice coding every day. Improvement does not happen by chance, it comes from repeating, making mistakes, and fixing them.

### The program I'm proudest of
The program I'm proudest of is the **Fix the Jeepney Code** activity from the Scaffold tile ([see the code in 02-Control-Structures](02-Control-Structures)). It was the first time I truly understood how code works, because I had to read it line by line, find what was wrong, and fix it myself. That moment showed me that code is not random: every symbol has a job.

### The program that almost made me give up
The program that almost made me give up is **School Coop Item (Inheritance)** from Topic 5 ([see the code in 05-Inheritance](05-Inheritance)). It needs 4 tabs to work together, and it was harder than the School Coop Item from Topic 4 because it added inheritance on top of classes and objects. I was confused about which tab did what and how the classes were connected, and it gave me a headache. I was halfway to giving up. What got me through was going back one tab at a time and asking one question about each: *what does this part store, and what does it do?* In the end, it became the program I'm most proud of finishing in that topic.

---

## What I Learned in Each Topic

### Topic 1: Java Basics
- **What I learned:** I learned how Java code actually runs, and that small symbols matter a lot: the semicolons, commas, and closing parentheses and braces. In **Variables and Data Types**, I learned how to store different kinds of values (`String`, `int`, `char`, `double`, `boolean`) and use a `final` constant. In **User Input** and **BMI Check**, I learned how to read values with `Scanner` and format the results with `printf`.
- **What was hard, and what helped:** **Org Shirt Order (Med)** was the hardest, because the program skipped my name input. The number of shirts is read before the name, and the leftover Enter was being read as the name. Adding `sc.nextLine()` after reading the number cleared the leftover Enter and fixed it.
- **My best program here:** [Variables and Data Types](01-Java-Basics)

### Topic 2: Control Structures
- **What I learned:** I learned how to make a program decide and repeat. I used `if-else` in **If Pass or Fail**, and `if`, `else if` and `else` in **Fare Discount**, **Report Card Checker** and **Library Fine Checker**. I used a `switch` in **Canteen Meal Order**. For repeating, I used `for` loops in **Daily Step Tracker** and **Turon Sales Tracker**, and `while` loops in **Savings Goal** and **E-Wallet Program** (a menu that repeats until the user picks 4). I used nested loops in **Classroom Seat Plan**, **PE Workout Counter** and **Condo Unit Numbers**, where `continue` skips floor 13.
- **What was hard, and what helped:** Nested loops were the hardest, especially **Classroom Seat Plan** and **Condo Unit Numbers**, because I had to figure out which loop controls the rows and which controls the units. Testing with small inputs, such as 3 rows and 4 seats, and comparing the output with what I expected helped me see that the inner loop finishes before the outer loop moves on.
- **My best program here:** Turon Sales Tracker, in [02-Control-Structures](02-Control-Structures)

### Topic 3: Methods and Arrays
- **What I learned:** I learned that an array can store many values under one name, and that each value is reached by its index, which starts at 0. In the **Hands-On Activity**, I stored five favorite numbers in an `int[]` array, filled it with a `for` loop using `favoriteNumbers.length`, and printed it back as `Number 1` to `Number 5`. In **Grade Classification**, I read any number of grades and counted how many pass (75 and above) and how many fail.
- **What was hard, and what helped:** The hard part of the **Hands-On Activity** was remembering that the index starts at 0 but the output should start at 1, so I had to print `i + 1`. Writing the loop condition as `i < favoriteNumbers.length` instead of using a fixed number helped me avoid going past the end of the array.
- **My best program here:** Hands-On Activity, in [03-Methods-and-Arrays](03-Methods-and-Arrays)

### Topic 4: Classes and Objects
- **What I learned:** I learned how to build my own class. In **School Coop Item**, `CoopItem` holds the `name`, `price`, and `stock` of an item. It has a constructor that sets those values, getters to read them, and a `setPrice` method that only accepts a price greater than 0. That showed me what encapsulation means: the data is `private`, and the class controls how it can change.
- **What was hard, and what helped:** Using two files together was hard at first, because I had to understand how the class and the main program connect. Reading `CoopItem.java` first, then looking at how `Esperanza.java` creates the object with `new CoopItem(...)` and calls `showInfo()` before and after the price update, helped me connect the two tabs.
- **My best program here:** School Coop Item, in [04-Classes-and-Objects](04-Classes-and-Objects)

### Topic 5: Inheritance
- **What I learned:** I learned that a class can build on another class through inheritance, so shared code is written once and reused instead of being copied. In **School Coop Item (Inheritance)**, `CoopItem` is the parent with the `name` and `price`. `Uniform` and `Book` use `extends CoopItem`, call `super(name, price)` in their constructors, and override `showInfo()` with `super.showInfo()` so the Item and Price lines are not repeated. `Uniform` also checks that the size is S, M, L or XL.
- **What was hard, and what helped:** **School Coop Item (Inheritance)** was the hardest activity. It was different from the Topic 4 School Coop Item, with 4 tabs and inheritance, and I kept getting lost in how the classes were connected. Reading the tabs one at a time, starting from the parent class `CoopItem`, helped me follow how `Uniform` and `Book` build on it.
- **My best program here:** School Coop Item (Inheritance), in [05-Inheritance](05-Inheritance)

---

## Final Reflection

### Did Pre-CS help me choose my college course?
To be honest, before I tried Pre-CS, I was fascinated by shows where developers code, and it looked fun. When I actually started doing it myself, I began to doubt my choice and think about other courses like business or culinary, because code is complex and I had no background in it. Even my previous school did not teach it. But I'm still determined. I know it will be a long journey, and I trust myself to improve and grow my knowledge over time. So I'm still planning to take Computer Science, but now I'm more realistic about how much practice it needs.

### My advice to an incoming Grade 11 Pre-CS learner
Don't dwell on your mistakes and don't doubt yourself, especially when coding feels hard. Not everyone picks up code at the same speed, because everyone has a different mind and different strengths. Keep your own pace, practice a little every day, and remember that every error you fix makes you a better future developer.
