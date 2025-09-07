package com.example.test_api_project.may_2025.solid;

public class InterfaceSergrationP {
    public static void main(String[] args) {
//        PaymentProcessor paymentProcessor = new PaymentProcessor(new UPIPyment());
//        paymentProcessor.process();

        PaymentProcessorLSP paymentProcessorLSP  = new PaymentProcessorLSP();
        paymentProcessorLSP.cardProceePayment(new CreditCardPaymentLSP());
        paymentProcessorLSP.processUPIPayment(new UPIPaymentLSP());

    }
}

/** Without Liskov Implementation ****/
class Payments{
    public void validateCard(){
        System.out.println("Default Validation");
    }
}
class CreditCardPayment extends Payments{
    @Override
    public void validateCard() {
        System.out.println("Card Is validated");
    }
}

class UPIPyment extends Payments{
    @Override
    public void validateCard() {
        throw new UnsupportedOperationException("UPI does not use card details!");
    }
}

class PaymentProcessor{
    Payments payments;

    public PaymentProcessor(Payments payments) {
        this.payments = payments;
    }

    public void process(){
        payments.validateCard();
    }
}

/***With LSP implementation ****/

interface PaymentI{
     void processPayment();
}

interface CardPayment extends PaymentI{
    void validateCard();
}

class CreditCardPaymentLSP implements CardPayment{

    @Override
    public void validateCard() {
        System.out.println("Card Is validated");
    }

    @Override
    public void processPayment() {
        System.out.println("Card Payment Processed");
    }
}

class UPIPaymentLSP implements PaymentI{

    @Override
    public void processPayment() {
        System.out.println("UPI Payment Processed");
    }
}

class PaymentProcessorLSP {
    public void processUPIPayment(UPIPaymentLSP upiPaymentLSP) {
        upiPaymentLSP.processPayment();
    }

    public void cardProceePayment(CreditCardPaymentLSP creditCardPaymentLSP) {
        creditCardPaymentLSP.validateCard();
        creditCardPaymentLSP.processPayment();
    }
}
