package org.example.STRUCTURALPATTERNS;

import java.util.HashMap;

interface PaymentProcessor {
    void pay(String orderId, long amountInRupees);
}

// Third-party library 1
class FastPayGateway {
    public void makePayment(String reference, long amountInPaise, String currency) {
        System.out.println("FastPay charged " + amountInPaise + " paise " + currency + " for " + reference);
    }
}

// Third-party library 2
class GlobalPay {
    public boolean sendMoney(java.util.Map<String, String> details) {
        // details contains keys: "id", "amount", "currency"
        System.out.println("GlobalPay processed " + details);
        return true;
    }
}

class FastPayAdapter implements PaymentProcessor{

    FastPayGateway fastPayGateway;
    FastPayAdapter(){
        this.fastPayGateway = new FastPayGateway();
    }


    @Override
    public void pay(String orderId, long amountInRupees) {
        fastPayGateway.makePayment(orderId,amountInRupees,"INR");
    }
}

class GlobalPayAdapter implements PaymentProcessor{

    GlobalPay globalPay;

    GlobalPayAdapter(){
        this.globalPay = new GlobalPay();
    }


    @Override
    public void pay(String orderId, long amountInRupees) {
        HashMap<String,String> paymentDetails = new HashMap<>();
        paymentDetails.putIfAbsent("key1","orderId , amountInRupees , USD");
        globalPay.sendMoney(paymentDetails);
    }
}

public class AdapterPattern {
    static void main() {
        new FastPayAdapter().pay("Travelling",600);
        new GlobalPayAdapter().pay("Shopping",346364);
    }
}
