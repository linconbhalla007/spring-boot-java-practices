package com.example.test_api_project.may_2025.designPatterns;

public class FactoryDesignPattern {
    public static void main(String[] args) {
        Notification notification = Notificationfactory.send("EMAIL");
        notification.sendNotification();
    }
}

interface Notification{
     void sendNotification();
}

class SMS implements Notification{
    @Override
    public void sendNotification() {
        System.out.println("Send SMS Notification");
    }
}
//hello test what are you doing
class Email implements Notification{
    @Override
    public void sendNotification() {
        System.out.println("Send Email Notification");
    }
}

class Text implements Notification{
    @Override
    public void sendNotification() {
        System.out.println("Send Text Notification");
    }
}

class Notificationfactory{
    public static Notification send(String str) {
        switch (str) {
            case "SMS":
                return new SMS();
            case "EMAIL":
                return new Email();
            case "TEXT":
                return new Text();
            default: throw new IllegalArgumentException("Unknown type");
        }
    }
}
