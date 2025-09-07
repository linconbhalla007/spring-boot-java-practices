package com.example.test_api_project.may_2025.designPatterns;

import java.security.PrivateKey;

public class CallRateBuilderExample {
    public static void main(String[] args) {
        CallDataRecord cdr = new CallDataRecord
                .CdrBuilder("Lincon","Postpaid")
                .caller("9812343583")
                .callType("STD")
                .duration(100)
                .build();
    }
}

class CallDataRecord{
    private final String caller;
    private final String receiver;
    private final String callType;
    private final int durationInSeconds;
    private final String networkType;
    private final String location;
    private final double rate;
    private final String customerId;
    private final String customerType;

    public CallDataRecord(CdrBuilder cdrBuilder) {
        this.caller = cdrBuilder.caller;
        this.receiver = cdrBuilder.receiver;
        this.callType = cdrBuilder.callType;
        this.durationInSeconds = cdrBuilder.durationInSeconds;
        this.networkType = cdrBuilder.networkType;
        this.location = cdrBuilder.location;
        this.rate = cdrBuilder.rate;
        this.customerId = cdrBuilder.customerType;
        this.customerType = cdrBuilder.customerType;
    }

    static class CdrBuilder{
        private String caller;
        private String receiver;
        private String callType;
        private int durationInSeconds;
        private String networkType;
        private String location;
        private double rate;
        private  String customerId;
        private  String customerType;

        public CdrBuilder(String customerId, String customerType) {
            this.customerId = customerId;
            this.customerType = customerType;
        }
        public CdrBuilder caller(String caller) {
            this.caller = caller;
            return this;
        }

        public CdrBuilder receiver(String receiver) {
            this.receiver = receiver;
            return this;
        }

        public CdrBuilder callType(String callType) {
            this.callType = callType;
            return this;
        }

        public CdrBuilder duration(int durationInSeconds) {
            this.durationInSeconds = durationInSeconds;
            return this;
        }

        public CdrBuilder networkType(String networkType) {
            this.networkType = networkType;
            return this;
        }

        public CdrBuilder location(String location) {
            this.location = location;
            return this;
        }

        public CdrBuilder rate(double rate) {
            this.rate = rate;
            return this;
        }

        public CallDataRecord build(){
            return new CallDataRecord(this);
        }
    }


    public String getCallType() {
        return callType;
    }

}

class RateCaluclator{

    public double caluclatePrice(CallDataRecord cdr){

        double ratePerSec = switch (cdr.getCallType()) {
            case "LOCAL" -> 0.5;
            case "STD" -> 1.0;
            case "ISD" -> 3.0;
            case "ROAMING" -> 2.0;
            default -> 1.0;
        };
        return ratePerSec;
    }
}
