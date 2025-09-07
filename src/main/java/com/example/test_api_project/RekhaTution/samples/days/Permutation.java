package com.example.test_api_project.RekhaTution.samples.days;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Permutation {

    public static void main(String[] args) {
        List<int[]> listOfArrays = createAscendingOrderList(5, 10);

        for (int i = 0; i < listOfArrays.size(); i++) {
            int[] array = listOfArrays.get(i);
            int indexElement = getIndexElement(array, i);
            System.out.println("Index " + i + ": " + Arrays.toString(array) + " - Index Element: " + indexElement);
        }
    }

    public static List<int[]> createAscendingOrderList(int numRows, int numCols) {
        List<int[]> listOfArrays = new ArrayList<>();

        for (int i = 0; i < numRows; i++) {
            int[] array = new int[numCols];
            for (int j = 0; j < numCols; j++) {
                array[j] = i * numCols + j;
            }
            listOfArrays.add(array);
        }

        return listOfArrays;
    }

    public static int getIndexElement(int[] array, int index) {
        if (index >= 0 && index < array.length) {
            return array[index];
        } else {
            // Handle the case when the index is out of bounds
            return -1; // You can choose a different value or throw an exception based on your requirements
        }
    }
}
