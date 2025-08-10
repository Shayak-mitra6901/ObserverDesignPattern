package Observable;

import Observer.NoticationAlertObserver;

public interface StockObservable {

    public void add(NoticationAlertObserver noticationAlertObserver);
    public void remove(NoticationAlertObserver noticationAlertObserver);
    public void notifySubscribe();
    public void setStockPrice(int newStockAddded);
    public int getStockPrice();

}
