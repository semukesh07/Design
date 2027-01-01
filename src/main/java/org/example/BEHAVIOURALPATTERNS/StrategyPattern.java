package org.example.BEHAVIOURALPATTERNS;

final class  Order{

    int weightKg;
    int distanceKm;
    int orderValue;

    Order(int weightKg , int distanceKm , int orderValue){
        this.weightKg = weightKg;
        this.distanceKm = distanceKm;
        this.orderValue = orderValue;
    }
}


interface ShippingStrategy {
    double calculate(Order order);
}

class StandardOrder implements ShippingStrategy{

    @Override
    public double calculate(Order order) {
        return  40 + (5 * order.weightKg);
    }
}

class ExpressOrder implements ShippingStrategy{

    @Override
    public double calculate(Order order) {
        return 100 + (10 * order.weightKg) + (2 * order.distanceKm);
    }
}

class FreeAboveThresholdShipping implements ShippingStrategy{

    ShippingStrategy fallback;

    FreeAboveThresholdShipping(ShippingStrategy fallback){
        this.fallback = fallback;
    }

    @Override
    public double calculate(Order order) {
        if(order.orderValue >= 1000){
            return 0;
        }
        return fallback.calculate(order);
    }
}

class ShippingCalculator{

    ShippingStrategy shippingStrategy;

    ShippingCalculator(ShippingStrategy shippingStrategy)
    {
        setShippingStrategy(shippingStrategy);
    }

    public void setShippingStrategy(ShippingStrategy shippingStrategy)
    {
        this.shippingStrategy = shippingStrategy;
    }

    public double getCost(Order o){
        return shippingStrategy.calculate(o);
    }
}


public class StrategyPattern {
    static void main() {
        ShippingCalculator shippingCalculator = new ShippingCalculator(new FreeAboveThresholdShipping(new ExpressOrder()));
        double cost = shippingCalculator.getCost(new Order(5,3,500));
        System.out.println(cost);
    }
}
