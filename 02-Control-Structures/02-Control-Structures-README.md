# Topic 2: Control Structures

## Programs
- **Fix the Jeepney**: fixed the three errors so the jeepney signboard program compiles and prints
- **Weekly Allowance**: reads a weekly allowance and divides it by 5 school days
- **Canteen Change**: computes the total of a meal order and the change from the cash given
- **If Pass or Fail**: uses `if-else` to print Passed for a grade of 75 or higher
- **Fare Discount**: uses `if`, `else if` and `else` to give the 20% jeepney fare discount by passenger type
- **Report Card Checker**: averages four grades and prints the descriptor, remarks and honor using `if` and `else if`
- **Library Fine Checker**: computes a library fine by book type and decides if borrowing is suspended
- **Canteen Meal Order**: uses a `switch` to pick the meal and price, then computes the total
- **Daily Step Tracker**: uses a `for` loop to total steps, find the average and count goal days
- **Turon Sales Tracker**: uses a `for` loop to total pieces and sales and count sold-out days
- **Savings Goal**: uses a `while` loop to add weekly savings until the price is reached
- **E-Wallet Program**: a `while` menu for cash in, payment, balance and exit
- **Classroom Seat Plan**: uses nested loops to print numbered seats row by row
- **Condo Unit Numbers**: uses nested loops and `continue` to skip floor 13
- **PE Workout Counter**: uses nested loops to print the reps of each set

## Sample Runs

**Fix the Jeepney**
```
Route: Matina - Roxas
Minimum Fare: P13
Seats: 22
```

**Weekly Allowance**
```
Enter you name: Juan Dela Cruz
Enter your allowance 385
Name: Juan Dela Cruz
Weekly Allowance: P385.00
Daily Allowance: P77.00
```

**Canteen Change**
```
Enter your price: 55
Enter the quantity: 2
Enter your cash: 200
Total: P110.00
Cash: P200.00
Change: P90.00
```

**If Pass or Fail**
```
Enter your name: Maria Clara
Enter your grade: 82
Name: Maria Clara
Grade: 82
Remarks: Passed
```

**Fare Discount**

Input:
```
S
```

Output:
```
Passenger: Student
Fare: P10.40
```

**Report Card Checker**
```
Enter your name: Crisostomo Ibarra
Enter your grade betch: 92
Enter your grade betch: 89
Enter your grade betch: 94
Enter your grade betch: 90
Outstanding
Name: Crisostomo Ibarra
Average: 91.25
Descriptor: Outstanding
Remarks: Passed
Honor: With Honors
```

**Library Fine Checker**
```
Enter your name: Isagani
Enter a type: R
Enter Days Overdue: 4
Borrower: Isagani
Days Overdue: 4
Fine: P80.00
Borrowing: Allowed
```

**Canteen Meal Order**
```
Enter a meal number: 1
Enter a quantity: 2
Meal: Chicken Adobo with Rice
Price: P65.00
Quantity: 2
Total: P130.00
```

**Daily Step Tracker**

Input:
```
7
8432
12057
6890
10000
9874
15210
4325
```

Output:
```
Day 1: 8432 steps
Day 2: 12057 steps
Day 3: 6890 steps
Day 4: 10000 steps
Day 5: 9874 steps
Day 6: 15210 steps
Day 7: 4325 steps
Total Steps: 66788
Average Steps: 9541.14
Days Goal Reached: 3
```

**Turon Sales Tracker**

Input:
```
5
96
120
85
134
110
```

Output:
```
Day 1: 96 pieces
Day 2: 120 pieces
Day 3: 85 pieces
Day 4: 134 pieces
Day 5: 110 pieces
Total Pieces: 545
Total Sales: P8175.00
Average per Day: 109.00
Sold-Out Days: 2
```

**Savings Goal**
```
Enter here: Pair of school shoes
Enter the price: 1299
Enter your savings: 150
Week 1: P150.00
Week 2: P300.00
Week 3: P450.00
Week 4: P600.00
Week 5: P750.00
Week 6: P900.00
Week 7: P1050.00
Week 8: P1200.00
Week 9: P1350.00
Item: Pair of school shoes
Weeks Needed: 9
Extra Money: P51.00
```

**E-Wallet Program**

Input:
```
250
2
13
1
500
2
865.50
3
4
```

Output:
```
Payment: P13.00 | Balance: P237.00
Cash In: P500.00 | Balance: P737.00
Payment declined. Not enough balance.
Balance: P737.00
Thank you!
Final Balance:P737.00
```

**Classroom Seat Plan**

Input:
```
6
7
```

Output:
```
Row 1:    1    2    3    4    5    6    7
Row 2:    8    9   10   11   12   13   14
Row 3:   15   16   17   18   19   20   21
Row 4:   22   23   24   25   26   27   28
Row 5:   29   30   31   32   33   34   35
Row 6:   36   37   38   39   40   41   42
Total Seats: 42
```

**Condo Unit Numbers**

Input:
```
11
15
3
```

Output:
```
Floor 11 : 1101 1102 1103
Floor 12 : 1201 1202 1203
Floor 14 : 1401 1402 1403
Floor 15 : 1501 1502 1503
Total Units: 12
```

**PE Workout Counter**

Input:
```
Push-ups
3
10
```

Output:
```
Exercise: Push-ups
Set 1: 1 2 3 4 5 6 7 8 9 10
Set 2: 1 2 3 4 5 6 7 8 9 10
Set 3: 1 2 3 4 5 6 7 8 9 10
Total Reps: 30
```
