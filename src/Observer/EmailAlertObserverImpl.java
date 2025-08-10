package Observer;

import Observable.StockObservable;

public class EmailAlertObserverImpl implements NoticationAlertObserver{

    String email;
    StockObservable observable;

    public EmailAlertObserverImpl(String email, StockObservable observable) {
        this.email = email;
        this.observable = observable;
    }

    @Override
    public void update() {
     sendMail(email, "product is in stock hurry up to buy it");
    }

    public void sendMail(String email, String message) {
        // Logic to send email
        System.out.println("Sending email to " + email + " with message: " + message);
    }
}
