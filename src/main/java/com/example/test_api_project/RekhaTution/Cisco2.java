package com.example.test_api_project.RekhaTution;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Cisco2 {
    public static String getIPAddressLocation(String ipAddress) throws IOException {
        String url = "https://freegeoip.app/json/" + ipAddress;
        HttpURLConnection connection = null;
        StringBuilder response = new StringBuilder();

        try {
            // Create connection
            URL requestUrl = new URL(url);
            connection = (HttpURLConnection) requestUrl.openConnection();
            connection.setRequestMethod("GET");

            // Read response
            BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            String inputLine;
            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }

        List<Map<String, Object>> users = new ArrayList<>();
        users.add(Map.of("name", "ali", "id", 1, "org_id", 1));
        users.add(Map.of("name", "linconi", "id", 2, "org_id", 2));

        return response.toString();
    }

    public static void main(String[] args) {
        try {
            String ipAddress = "15.231.268.11"; // Sample IP address
            String locationData = getIPAddressLocation(ipAddress);
            System.out.println(locationData);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
