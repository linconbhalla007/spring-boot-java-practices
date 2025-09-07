package com.example.test_api_project.RekhaTution;


import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

import java.io.IOException;

public class ConsoleDataFetcher {
    public static void main(String[] args) {
        try {
            Document doc = Jsoup.connect("https://www.giva.co/products/silver-flowery-snowflake-studs").get();
           Element element = doc.select(".price-item--sale").first();

            if (element != null) {
                System.out.println(element.text());
            } else {
                System.out.println("Element not found.");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
