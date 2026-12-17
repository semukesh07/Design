package org.example.SOLID;


interface DiscountCalculator {
    double calculateDiscount(double amount);
}

class RegularCustomer implements  DiscountCalculator{

    @Override
    public double calculateDiscount(double amount) {
        return amount * 0.05;
    }
}

class PremiumCustomer implements  DiscountCalculator{

    @Override
    public double calculateDiscount(double amount) {
        return amount * 0.15;
    }
}

class VipCustomer implements  DiscountCalculator{

    @Override
    public double calculateDiscount(double amount) {
        return amount * 0.25;
    }
}

class Student implements DiscountCalculator{

    @Override
    public double calculateDiscount(double amount) {
        return amount * 0.25;
    }
}

class DiscountService{

    DiscountCalculator d ;
    DiscountService(DiscountCalculator d){
        this.d = d;
    }

    double calculateDiscount(double amount){
        return d.calculateDiscount(amount);
    }
}

public class OpenClosedPrinciple {
    static void main(String[] args){

        DiscountService discountService = new DiscountService(new Student());
        double discount = discountService.calculateDiscount(10000);
        System.out.println(discount);
    }
}
