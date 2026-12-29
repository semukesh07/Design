package org.example.BEHAVIOURALPATTERNS;

import java.util.ArrayList;
import java.util.List;

interface PriceObserver {
    void update(String symbol, double oldPrice, double newPrice);
}

class MobileAppDisplay implements PriceObserver{

    @Override
    public void update(String symbol, double oldPrice, double newPrice) {
        System.out.println("MOBILE ALERT :  Symbol  : " + symbol + " Old price : " + oldPrice + " New price : " + newPrice);
    }
}

class EmailAlert implements PriceObserver{

    @Override
    public void update(String symbol, double oldPrice, double newPrice) {
        double change = Math.abs(newPrice - oldPrice) / oldPrice;
        if (change > 0.05) System.out.println("EMAIL ALERT: " + symbol + " moved " + (change * 100) + "%");
    }
}

class PriceLogger implements  PriceObserver{

    @Override
    public void update(String symbol, double oldPrice, double newPrice) {
        String Status = newPrice > oldPrice ? "UP" : "DOWN";
        System.out.println("PRICE LOGGER : price of the : " + symbol + " moved -> " + Status );
    }
}

class Stock {

    List<PriceObserver> subscribers = new ArrayList<>();

    String Symbol;
    double price;

    public Stock (String symbol  , int intialPrice) {
        this.Symbol = symbol;
        this.price = intialPrice;
    }

    public void subscribe(PriceObserver p){
        subscribers.add(p);
    }

    public void unsubscribe(PriceObserver o){
        subscribers.remove(o);
    }

    public void setPrice(double newPrice){
        if(newPrice < 0){
            throw new IllegalArgumentException("Price cannot be negative");
        }
        if(price == newPrice){return;}

        double old = price;
        price = newPrice;
        for(PriceObserver p : subscribers){
            p.update(Symbol,old,price);
        }
    }

}


public class ObserverPattern {
    static void main() {
       Stock tcs = new Stock("TCS" , 200);
        tcs.subscribe(new EmailAlert());
        tcs.subscribe(new MobileAppDisplay());
        tcs.subscribe(new PriceLogger());

        tcs.setPrice(201);
        System.out.println("  ");
        tcs.setPrice(201);
        System.out.println("  ");
        tcs.setPrice(250);

    }
}
