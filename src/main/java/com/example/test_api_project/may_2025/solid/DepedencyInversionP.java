package com.example.test_api_project.may_2025.solid;

/** DIP stands High level Module should not based on low level module
 * it should be based on Abstraction or Interface
 */
public class DepedencyInversionP {

    public static void main(String[] args) {
        /**befor DIP**/
//        ShoppingMall shoppingMall = new ShoppingMall(new DebitCard());
//        shoppingMall.chekOut(1000);

        /**DIP Implementation**/
        ShopingMall1 shopingMall1 = new ShopingMall1(new Cash());
        shopingMall1.checkOut(200);

    }
}

/**-----befor DIP implementation ------***/
/**This is low level module***/
class DebitCard{
    public void makePayment(int amount){
        System.out.println("Make A Debit Card Payment:"+amount);
    }
}

/**This is High level module***/
class ShoppingMall{
    DebitCard debitCard;

    public ShoppingMall(DebitCard debitCard){
        this.debitCard =debitCard;
    }

    public void chekOut(int amount){
        debitCard.makePayment(amount);
    }
}

/** this ShopingMall tightlyCoupled with DebitCard
 * in future need to Implement UPI, CreditCard payment
 * its difficult so its break the DIP
 */

/**-----After DIP implementation ------***/

/**Low Level Module ***/
interface Payment{
    void makePayment(int amount);
}

/***implemention in various Different Payment method ***/
class DebitCard1 implements Payment{
    @Override
    public void makePayment(int amount) {
        System.out.println("Make A Debit Card Payment:"+amount);
    }
}
class CreditCard implements Payment{
    @Override
    public void makePayment(int amount) {
        System.out.println("Make A Credit Card Payment:"+amount);
    }
}

class UPI implements Payment{
    @Override
    public void makePayment(int amount) {
        System.out.println("Make A UPI Payment:"+amount);
    }
}
class Cash implements Payment{
    @Override
    public void makePayment(int amount) {
        System.out.println("Make A Cash Payment:"+amount);
    }
}

/**Low Level Module ***/
class ShopingMall1 {
    Payment payment;
    public ShopingMall1(Payment payment){
        this.payment=payment;
    }

    public void checkOut(int amount) {
        payment.makePayment(amount);
    }
}