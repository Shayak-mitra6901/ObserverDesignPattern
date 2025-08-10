package Observable;

import Observer.NoticationAlertObserver;

import java.util.ArrayList;
import java.util.List;

public class iphoneObservableImpl implements StockObservable{

    public List<NoticationAlertObserver> noticationAlertObservers=new ArrayList<>();
    public int stockCount=0;

    @Override
    public void add(NoticationAlertObserver noticationAlertObserver) {
        noticationAlertObservers.add(noticationAlertObserver);
    }

    @Override
    public void remove(NoticationAlertObserver noticationAlertObserver) {
        noticationAlertObservers.remove(noticationAlertObserver);
    }

    @Override
    public void notifySubscribe() {
     for(NoticationAlertObserver observer: noticationAlertObservers) {
         observer.update();
     }
    }

    @Override
    public void setStockPrice(int newStockAdded) {
        stockCount+=newStockAdded;
      if(stockCount<0) {
          System.out.println("No new stock added");
          return;
      }
      if(newStockAdded>0) {
          notifySubscribe();
      }

    }

    @Override
    public int getStockPrice() {
        return stockCount;
    }
}
