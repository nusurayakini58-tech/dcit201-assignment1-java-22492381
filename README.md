# DCIT 201 – Java Assignment 1

## Student Information

- **Name:** ABDUL NUSURA YAKINI
- **Student ID:** 22492381
- **Course:** DCIT 201 – Programming I
- **Programming Language:** Java
- **GitHub Repository:** https://github.com/nusurayakini58-tech/dcit201-assignment1-java-22492381

---

## Project Description

This project contains four Java programming questions demonstrating the four major principles of Object-Oriented Programming (OOP):

1. Encapsulation
2. Inheritance
3. Polymorphism
4. Abstraction

Each question is stored in its own folder and includes a test program demonstrating its functionality.

---

# Question 1: Encapsulation

**Folder:** `q1-encapsulation`

### Description

This question implements a Mobile Money Wallet using encapsulation.

The `MoMoWallet` class protects its data using private fields and provides controlled access through public methods.

### Main Features

- Private wallet attributes.
- Deposit and withdrawal operations.
- PIN verification.
- Money transfers between wallets.
- Daily withdrawal limit.
- PIN changing.
- Phone number validation.
- Transaction counting.
- Masked phone number display.

### Files

- `MoMoWallet.java`
- `WalletTest.java`

### How to Compile and Run

```powershell
cd q1-encapsulation
javac *.java
java WalletTest
```

### Test Output

```text
===== MOBILE MONEY WALLET TEST =====

1. Valid Deposit:
Deposit GHS 6000: true

2. Invalid Deposit:
Deposit GHS -500: false

3. Withdrawal with Wrong PIN:
Withdraw GHS 500: false

4. Successful Withdrawal:
Withdraw GHS 1000: true

5. Transfer Between Wallets:
Transfer GHS 2000: true

6. Withdrawal Larger Than Balance:
Withdraw GHS 10000: false

7. Withdrawal Breaking Daily Limit:
Withdraw GHS 3000: false

8. PIN Change:
Change PIN: true
Withdraw using new PIN: true

9. Invalid Phone Number:
Exception caught: Invalid phone number.

===== FINAL WALLET DETAILS =====
Abdul Nusura Yakini (024****567): GHS 2500.00
Ama Mensah (055****543): GHS 2000.00

Wallet 1 Transactions: 4
Wallet 2 Transactions: 1
```

### Explanation of Encapsulation

Encapsulation is the OOP principle of combining data and methods within a class while restricting direct access to the internal data.

In this question, the wallet attributes are declared private. This prevents other classes from directly modifying sensitive information such as the balance and PIN.

Public methods such as `deposit()`, `withdraw()`, `transfer()` and `changePin()` provide controlled access and enforce the wallet's rules.

---

# Question 2: Inheritance

**Folder:** `q2-inheritance`

### Description

This question demonstrates inheritance through a vehicle fare calculation system.

The parent class `Vehicle` contains common vehicle attributes and methods. The other vehicle classes inherit from it and provide specialized functionality.

### Class Hierarchy

```text
                  Vehicle
                     |
       +-------------+-------------+
       |             |             |
     Trotro         Taxi      IntercityBus
                                  |
                                VipBus
```

### Main Features

- Parent and child classes.
- Constructor usage and inheritance.
- Method overriding.
- Fare calculation.
- Vehicle registration numbers and capacities.
- Specialized vehicle information.
- Multilevel inheritance through `VipBus`.

### Files

- `Vehicle.java`
- `Trotro.java`
- `Taxi.java`
- `IntercityBus.java`
- `VipBus.java`
- `VehicleTest.java`

### How to Compile and Run

```powershell
cd q2-inheritance
javac *.java
java VehicleTest
```

### Test Output

```text
========== VEHICLE FARE DETAILS ==========
Distance: 20.0 km

Reg: GR-1234-24 | Capacity: 15
Fare: GHS 40.00
------------------------------------------
Reg: GR-5678-24 | Capacity: 18 | Route: Madina to Accra
Fare: GHS 24.00
------------------------------------------
Reg: GR-9012-24 | Capacity: 4 | A/C: Yes
Fare: GHS 50.40
------------------------------------------
Reg: GR-3456-24 | Capacity: 50 | Company: VIP Jeoun
Fare: GHS 55.00
------------------------------------------
Reg: GR-7890-24 | Capacity: 40 | Company: OA Travel | Wi-Fi: Yes
Fare: GHS 90.00
------------------------------------------
```

### Explanation: Final Method

The `getRegistrationNumber()` method in the `Vehicle` class is declared `final`.

Attempting to override this method in `Taxi` produces a compilation error because Java does not allow a subclass to override a final method.

The error is:

```text
getRegistrationNumber() in Taxi cannot override
getRegistrationNumber() in Vehicle;
overridden method is final
```

The `final` keyword prevents subclasses from changing the implementation of this method.

---

# Question 3: Polymorphism

**Folder:** `q3-polymorphism`

### Description

This question implements an employee payroll system demonstrating polymorphism.

The parent class `Employee` is extended by `HourlyEmployee`, `CommissionEmployee` and `Intern`.

Each employee type provides its own implementation of payroll calculations.

### Main Features

- Method overriding.
- Runtime polymorphism.
- Method overloading.
- Inheritance.
- Employee payroll calculations.
- Bonus calculations.
- Pattern matching with `instanceof`.

### Files

- `Employee.java`
- `HourlyEmployee.java`
- `CommissionEmployee.java`
- `Intern.java`
- `Payroll.java`
- `PayrollTest.java`

### How to Compile and Run

```powershell
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Test Output

```text
========== EMPLOYEE PAYROLL ==========
Name: Abdul Yakini | Staff ID: ST001 | Role: Salaried | Pay: GHS 3000.00
Name: Amina Mensah | Staff ID: ST002 | Role: Hourly | Pay: GHS 3800.00
Name: Kwame Owusu | Staff ID: ST003 | Role: Commission | Pay: GHS 2500.00
Name: Akosua Boateng | Staff ID: ST004 | Role: Intern | Pay: GHS 1200.00

========== TOTAL PAYROLL ==========
Total Payroll: GHS 10500.00

========== BONUS CALCULATIONS ==========
10% Bonus: GHS 250.00
15% Bonus: GHS 375.00

========== EMPLOYEE DESCRIPTIONS ==========
Abdul Yakini receives a fixed monthly salary of GHS 3000.00.
Amina Mensah worked 180.0 hours.
Kwame Owusu made sales of GHS 10000.00.
Akosua Boateng receives a fixed stipend of GHS 1200.00.
```

### Explanation: Compile-Time and Runtime Polymorphism

**Compile-time polymorphism** occurs when a method is overloaded. The compiler determines which method to call based on the arguments supplied.

In this project, `calculateBonus()` is overloaded to accept either an employee alone or an employee together with a specified percentage.

**Runtime polymorphism** occurs when a subclass overrides a method inherited from its parent class. The method executed is determined by the actual object at runtime.

In this project, each employee type overrides methods such as `calculatePay()` and `getRole()`.

Using an `Employee[]` array allows different employee objects to be stored and processed through their common parent type. Java then calls the appropriate overridden method for each actual employee object.

---

# Question 4: Abstraction

**Folder:** `q4-abstraction`

### Description

This question implements a notification system using abstraction and interfaces.

The abstract class `Notification` defines common notification attributes and methods, while individual notification classes provide their own implementations.

The `Schedulable` interface defines the scheduling behaviour.

### Main Features

- Abstract classes.
- Interfaces.
- Method overriding.
- Recipient validation.
- SMS cost calculation.
- Email and push notifications.
- Notification scheduling.
- Notification service management.
- Runtime polymorphism.

### Files

- `Notification.java`
- `Schedulable.java`
- `SmsNotification.java`
- `EmailNotification.java`
- `PushNotification.java`
- `NotificationService.java`
- `NotificationTest.java`

### How to Compile and Run

```powershell
cd q4-abstraction
javac *.java
java NotificationTest
```

### Test Output

```text
===== SENDING NOTIFICATIONS =====
Channel: SMS | Recipient: 0241234567 | Message: Your mobile money transaction ... | Cost: GHS 0.05
Channel: Email | Recipient: abdul@example.com | Message: Your assignment submission has... | Cost: GHS 0.00
Channel: Push | Recipient: tok_1234567890 | Message: You have received a new notifi... | Cost: GHS 0.00
Failed: Invalid recipient for SMS
Channel: SMS | Recipient: 0201234567 | Message: This is a very long SMS messag... | Cost: GHS 0.10

Total Notification Cost: GHS 0.15

===== SCHEDULING NOTIFICATIONS =====
SMS scheduled for 2026-12-27 09:00 to 0241234567
Email scheduled for 2026-12-27 09:00 to abdul@example.com
SMS scheduled for 2026-12-27 09:00 to 0201234567
```

### Why Does `new Notification(...)` Produce a Compilation Error?

`Notification` is an abstract class. Abstract classes cannot be instantiated directly.

Therefore, attempting to create an object using:

```java
Notification notification = new Notification("0241234567", "Hello");
```

produces a compilation error because the class is abstract.

Instead, objects must be created from concrete subclasses such as `SmsNotification`, `EmailNotification` or `PushNotification`.

### Why Is Notification an Abstract Class and Schedulable an Interface?

`Notification` is an abstract class because all notification types share common attributes and behaviour, including the recipient, message and sending process.

However, each notification type implements its own channel, recipient validation and cost calculation.

`Schedulable` is an interface because scheduling is a behaviour that can be implemented by different notification types without requiring them to share another parent class.

In this project, SMS and email notifications implement `Schedulable`, while push notifications do not.

---

# How to Run the Complete Project

Each question must be compiled and executed from its own folder.

| Question | Folder | Test Class |
|---|---|---|
| Q1 – Encapsulation | `q1-encapsulation` | `WalletTest` |
| Q2 – Inheritance | `q2-inheritance` | `VehicleTest` |
| Q3 – Polymorphism | `q3-polymorphism` | `PayrollTest` |
| Q4 – Abstraction | `q4-abstraction` | `NotificationTest` |

For each folder, use:

```powershell
javac *.java
java TestClassName
```

Replace `TestClassName` with the appropriate test class listed above.

---

# AI Usage Declaration

AI tools were used to assist with understanding the assignment requirements, reviewing code structure and debugging programming errors.

I reviewed, compiled and tested the programs to verify that they work according to the assignment requirements.

---

## Conclusion

This project demonstrates the four fundamental principles of Object-Oriented Programming in Java: encapsulation, inheritance, polymorphism and abstraction.

Each question includes its own implementation and test program to demonstrate the required functionality.