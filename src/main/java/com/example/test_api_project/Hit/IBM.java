package com.example.test_api_project.Hit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class IBM {

    // product having price and cat. filter prodct price>50 cat is electronics
    // groupby category
    public static void main(String[] args) {

        List<Product> products = new ArrayList<>();
        products.add(new Product("electronics",100));
        products.add(new Product("TV",50));
        products.add(new Product("electronics",30));
        products.add(new Product("electronics",60));
        List<Product> filteredList = products.stream()
                .filter(product -> product.getPrice()>50&&product.getCategory().equalsIgnoreCase("electronics"))
                .collect(Collectors.toList());

        Map<String,List<Product>> listOfGroupProduct = products.stream().collect(Collectors.groupingBy(Product::getCategory));
        filteredList.forEach(op->System.out.println("--"+op.getCategory()+"Price="+op.getPrice()));
    //item3--100
        //filter Map
        Map<String,Integer> item = new HashMap<>();
        item.put("Item1",10);
        item.put("Item2",30);
        item.put("Item3",50);

        Map<String,Integer> filterMap = item.entrySet().stream()
                .filter(entry ->entry.getValue()>50)
                .collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue));



    }
}

class Product{
    String category;
    int price;

    public Product(String category, int price) {
        this.category = category;
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}
