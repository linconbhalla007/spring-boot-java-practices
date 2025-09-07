package com.example.test_api_project.AI_test;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class InvoiceGenerater {


    public static void main(String[] args) {
        int customer_id = 2345;
        boolean billingprofile  =true;

        if(!billingprofile){

        }else {
            // deduct from the customer wallet
            //rabbitMq event
        }
        List<Integer> amount = Arrays.asList(10,23,12,4,5,6);
        int count = amount.stream().
                mapToInt(Integer::intValue).sum();
        System.out.println("---"+count);

        List<Customer> customerList = Arrays.asList((new Customer(1,"lincon",883, "prepaid")),
                (new Customer(1,"lincon",10, "Postpaid")),
        (new Customer(1,"lincon",11, "Postpaid")));
        List<Customer> thirdHighestBill = customerList.stream()
                .filter(customer -> "Postpaid".equals(customer.getCustomerType())).
                sorted(Comparator.comparingDouble(Customer::getBillamount).reversed())
                .limit(3).toList();

        thirdHighestBill.forEach(customer -> System.out.println("--"+customer.getBillamount()));

    }


//    Get /customer/_search
//    {
//        "query":{
//            "match":{
//                "customerId":2345
//        }
//    }
//    }
//    }
}
