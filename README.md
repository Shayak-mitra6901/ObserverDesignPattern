# Observer Pattern Example in Java

This project demonstrates the implementation of the Observer design pattern in Java. The pattern is used to allow multiple observer objects to receive updates when the state of an observable object changes.

## Structure

- **Observable**: Interface and implementation for the subject being observed (e.g., `StockObservable`, `iPhoneObservableImpl`).
- **Observer**: Interface and concrete observers (e.g., `EmailAlertObserverImpl`, `MobileAlertObserverImpl`) that react to changes in the observable.

## How It Works

1. Observers register themselves with the observable.
2. When the observable's state changes (e.g., stock availability), it notifies all registered observers.
3. Observers perform their specific actions (e.g., send email or mobile alerts).

## Example Usage

```java
StockObservable iphoneStock = new iPhoneObservableImpl();
NoticationAlertObserver emailObserver = new EmailAlertObserverImpl("user@example.com", iphoneStock);
NoticationAlertObserver mobileObserver = new MobileAlertObserverImpl("1234567890", iphoneStock);

iphoneStock.add(emailObserver);
iphoneStock.add(mobileObserver);

iphoneStock.setStockCount(10); // Triggers notifications to all observers
