# dcit201-assignment1-java--22448160-
Assignment 1 DCIT 201 on java

## QUESTION 1: ENCAPSULATION – MOBILE MONEY WALLET

**Encapsulation** means keeping data private and controlling access through methods.

The `MoMoWallet` class uses private fields to protect sensitive information such as the PIN and balance.

### Why is there no setBalance() and getPin()?

There is no `setBalance()` because users should only change their balance through valid transactions such as deposits, withdrawals and transfers.

There is no `getPin()` because the PIN is confidential and should not be accessible from outside the class.

### What if balance were public?

Anyone could change the balance without making a valid transaction. This could cause fraud, incorrect balances and security problems.

**Conclusion:** Encapsulation protects data and ensures transactions follow the correct rules.

---

## QUESTION 2: INHERITANCE – TRANSPORT FARES

**Inheritance** allows a class to reuse properties and methods from another class.

### Class Hierarchy

```text
          Vehicle
             |
    ---------------------
    |        |          |
  Trotro   Taxi    IntercityBus
                         |
                       VipBus
```

The `Vehicle` class contains common properties such as registration number, capacity and base fare. The subclasses inherit these properties and add their own features.

### Why is inheritance useful?

- Reduces code duplication.
- Promotes code reuse.
- Makes programs easier to maintain.

### Overriding getRegistrationNumber()

Attempting to override this method in Taxi produces an error similar to:

```text
error: getRegistrationNumber() in Taxi
cannot override getRegistrationNumber() in Vehicle
overridden method is final
```

**Explanation:** The `final` keyword prevents subclasses from overriding the method.

**Conclusion:** Inheritance allows related classes to share code while having their own features.

---

## QUESTION 3: POLYMORPHISM – STAFF PAYROLL

**Polymorphism** means one method or interface can have different behaviours.

### Compile-Time Polymorphism

This is demonstrated through method overloading:

```java
calculateBonus(Employee e)
calculateBonus(Employee e, double percent)
```

Java selects the method based on the arguments provided.

### Run-Time Polymorphism

This is demonstrated through method overriding in the employee subclasses.

Each employee calculates pay differently.

### Why does Employee[] display the correct roles?

All employee objects are stored in an `Employee[]` array, but Java uses the actual object type to execute the correct overridden methods.

For example, an HourlyEmployee displays "Hourly", while an Intern displays "Intern".

**Conclusion:** Polymorphism allows different employee types to be managed using one common parent class.

---

## QUESTION 4: ABSTRACTION – STUDENT NOTIFICATION SERVICE

**Abstraction** means hiding implementation details and showing only essential features.

### Why is Notification abstract?

Notification is abstract because it provides a general structure for SMS, email and push notifications. Each subclass implements its own validation and cost methods.

### Attempting to create a Notification object

```java
Notification n = new Notification("0241234567", "Hello");
```

Compiler error:

```text
error: Notification is abstract;
cannot be instantiated
```

**Explanation:** Abstract classes cannot be instantiated directly. Objects must be created from their concrete subclasses.

### Why is Schedulable an interface?

Schedulable defines a scheduling capability. SMS and Email implement it because they support scheduling, while PushNotification does not.

### Difference

- **Abstract class:** Provides common properties and methods for related classes.
- **Interface:** Defines behaviours that implementing classes must provide.

**Conclusion:** Abstraction makes the notification system flexible and easier to maintain.

---

## GENERAL CONCLUSION

This assignment demonstrates the four main OOP principles:

1. **Encapsulation:** Protects data using private fields and public methods.
2. **Inheritance:** Allows classes to reuse properties and methods.
3. **Polymorphism:** Allows methods to behave differently depending on the object.
4. **Abstraction:** Hides implementation details and exposes essential features.

These principles make Java programs more secure, reusable, flexible and easier to maintain.

#**HOW AI WAS USED IN THIS ASSIGNMENT**
AI was used in various ways in this assignment. These ways include;
1. In some cases where I wasn't sure whether to create a subclass or not, AI assisted me.
2. I also used ask AI to give me how my code was supposed to look like using other examples in cases where I had some syntax errors
3. finally AI assistance was used when I had an error pushing my Work to github. 
