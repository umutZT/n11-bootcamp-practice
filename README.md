
# Payment System Integration

A simple Java application demonstrating an extensible payment processing system. This project was developed to show how to integrate new payment methods into an existing system without breaking the current code structure, strictly adhering to **SOLID** software design principles.

## 🚀 Project Overview

The core objective of this project is to simulate a payment screen where users can choose from multiple payment options. The system starts with a default payment method (Credit Card) and demonstrates how seamlessly new methods (PayPal, Apple Pay) can be integrated.

## 📐 Design Decisions & Approach

To meet the requirements, the project utilizes the **Strategy Design Pattern**. Instead of using tightly coupled code or complex `if/else` (or `switch`) statements to determine the payment flow, the system abstracts the payment logic into a common interface.

### SOLID Principles Applied

* **Single Responsibility Principle (SRP)**
  Each class has one specific job. `PaymentService` handles the payment orchestration and listing logic, while each payment class (`CreditCard`, `Paypal`, `ApplePay`) only represents its own specific payment data and rules. *(Assuming user input/interaction is handled separately in a `Main` class).*

* **Open/Closed Principle (OCP)**
  The system is open for extension but closed for modification. Adding a new payment method (like PayPal or Apple Pay) only requires creating a new class that implements the `PaymentMethod` interface — no existing code inside `PaymentService` needs to change.

* **Liskov Substitution Principle (LSP)**
  All payment classes implement the `PaymentMethod` interface, meaning they can be used interchangeably wherever a `PaymentMethod` is expected. The `PaymentService` can process any valid payment object without knowing its concrete type, and the program will continue to behave correctly.

* **Interface Segregation Principle (ISP)**
  The `PaymentMethod` interface is kept lean and highly focused, containing only the strictly necessary methods (`getCardName` and `getPayment`). Implementing classes are not forced to depend on or implement methods they do not use.

* **Dependency Inversion Principle (DIP)**
  High-level modules should not depend on low-level modules; both should depend on abstractions. `PaymentService` depends on the `PaymentMethod` abstraction (the interface), not on concrete implementations (like `CreditCard`). This decouples the service from the payment details, making the system highly flexible, modular, and easier to test.

## 📂 Project Structure

* `PaymentMethod.java` - The common interface implemented by all payment strategies.
* `CreditCard.java` - The existing/default payment method.
* `Paypal.java` - A newly integrated payment method.
* `ApplePay.java` - A newly integrated payment method.
* `PaymentService.java` - The service class that executes the payment flow and displays options using dependency injection via method parameters.

