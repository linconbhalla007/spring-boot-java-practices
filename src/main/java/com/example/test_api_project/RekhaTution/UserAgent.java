package com.example.test_api_project.RekhaTution;

import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

import java.io.IOException;


public class UserAgent {
    public static void main(String[] args) {

//        String url = "https://www.giva.co/products/silver-zircon-drizzle-drop-earrings";
//        String[] parameters = {".price-item--sale", ".main__title", ".main__title.silver", ".product__media media media--transparent"};

        String url = "https://www.amazon.in/dp/B07DYHW69D";
        String[] parameters = {".a-size-large product-title-word-break", ".a-size-extra-large inemi-amount", ".a-list-item"};

        try {
            // Set a custom user agent
            String userAgent = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/58.0.3029.110 Safari/537.3";

            // Connect to the URL with the custom user agent
            Connection connection = Jsoup.connect(url).userAgent(userAgent);
            Document doc = connection.get();

            for (String parameter : parameters) {
                Element element = doc.select(parameter).first();
                if (element != null) {
                    System.out.println(parameter + ": " + element.text());
                } else {
                    System.out.println(doc.title());
                    System.out.println("Element not found for parameter: " + parameter);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}

