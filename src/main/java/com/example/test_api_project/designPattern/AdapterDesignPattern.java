package com.example.test_api_project.designPattern;

public class AdapterDesignPattern {
    PaymentProcessor paymentProcessor;

    public AdapterDesignPattern(PaymentProcessor paymentProcessor) {
        this.paymentProcessor = paymentProcessor;
    }

    public void placeOrder(double amt){
        System.out.println("Order Placed!");
        paymentProcessor.processPayment(amt);
    }

    public static void main(String[] args) {
        AdapterDesignPattern adapterDesignPattern = new AdapterDesignPattern(new StripPaymentProcessor());
        adapterDesignPattern.placeOrder(100);

    }
}

//payment interface
interface PaymentProcessor{
    void processPayment(double amount);
}


class RozerPayAPI{
    public void initiateRazorpay(double amt) {
        System.out.println("Paid " + amt + " using Razorpay");
    }
}

class StripPayAPI{
    public void initiateRazorpay(double amt) {
        System.out.println("Paid " + amt + " using Strip");
    }
}
class StripPaymentProcessor implements PaymentProcessor{
    StripPayAPI stripPayAPI =new StripPayAPI();
    @Override
    public void processPayment(double amount) {
        stripPayAPI.initiateRazorpay(amount);
    }
}

class RozerPayProcessor implements PaymentProcessor{
    RozerPayAPI rozerPayAPI =new RozerPayAPI();
    @Override
    public void processPayment(double amount) {
        rozerPayAPI.initiateRazorpay(amount);
    }
}


