package com.example.test_api_project.RekhaTution;

public class CiscoExam {
    public static void main(String[] args) {
        // Example usage
        String[] ipAddresses = {"15.231.268.11","234.11.89.45", "249.255.12.91","178.102.163.34"};
        int[] regions = getRegions(ipAddresses);

        // Output the regions
        for (int region : regions) {
            System.out.println(region);
        }
    }

    public static int[] getRegions(String[] ipAddresses) {
        int n = ipAddresses.length;
        int[] result = new int[n];

        for (int i = 0; i < n; i++) {
            String ipAddress = ipAddresses[i];
            int region = classifyIP(ipAddress);
            result[i] = region;
        }

        return result;
    }

    private static int classifyIP(String ipAddress) {
        String[] octets = ipAddress.split("\\.");

        if (octets.length != 4) {
            return -1; // Invalid IP
        }

        int firstOctet = Integer.parseInt(octets[0]);

        if (firstOctet >= 0 && firstOctet <= 127) {
            return -1;
        } else if (firstOctet >= 128 && firstOctet <= 191) {
            return 2;
        } else if (firstOctet >= 192 && firstOctet <= 223) {
            return 3;
        } else if (firstOctet >= 224 && firstOctet <= 239) {
            return 4;
        } else if (firstOctet >= 240 && firstOctet <= 255) {
            return 5;
        } else {
            return -1; // Invalid IP
        }
    }
}
