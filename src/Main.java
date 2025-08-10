import Observable.StockObservable;
import Observable.iphoneObservableImpl;
import Observer.EmailAlertObserverImpl;
import Observer.MobileAlertObserverImpl;
import Observer.NoticationAlertObserver;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        StockObservable iPhoneObservable = new iphoneObservableImpl();

        NoticationAlertObserver observer1= new EmailAlertObserverImpl("shayakmitra@gmail.com",iPhoneObservable);
        NoticationAlertObserver observer2= new EmailAlertObserverImpl("shomikmitra@gmail.com",iPhoneObservable);
        NoticationAlertObserver observer3= new MobileAlertObserverImpl("xyz@email.com",iPhoneObservable);

        iPhoneObservable.add(observer1);
        iPhoneObservable.add(observer2);
        iPhoneObservable.add(observer3);

        iPhoneObservable.setStockPrice(10);
        iPhoneObservable.setStockPrice(-10);
        iPhoneObservable.setStockPrice(20);
    }
}