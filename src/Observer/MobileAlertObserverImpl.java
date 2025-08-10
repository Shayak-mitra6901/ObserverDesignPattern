package Observer;

import Observable.StockObservable;

public class MobileAlertObserverImpl implements NoticationAlertObserver{
    String username;
    StockObservable stockObservable;

    public MobileAlertObserverImpl(String emailId, StockObservable stockObservable) {
        this.username = emailId;
        this.stockObservable = stockObservable;
    }

    @Override
    public void update() {
        sendMsgOnMobile(username,"product is in stock hurry up and buy it");
    }

    private void sendMsgOnMobile(String userName, String message) {
        System.out.println("Sending message to " + userName + ": " + message);
    }


}
