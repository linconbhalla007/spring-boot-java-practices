package com.example.test_api_project.XBIA;

import jakarta.persistence.criteria.CriteriaBuilder;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class XebiaExama {
    public static void main(String[] args) {
        ArrayList<Integer> intDataItem = new ArrayList<>();

        for(int i =0 ; i<20; i++){
            intDataItem.add(i);
        }

        List<List<Integer>> result = getChunks(intDataItem,20);
        for(List<Integer> items : result){
            System.out.println(items);
        }

    }

    public static List<List<Integer>> getChunks(List<Integer> list, int chunkSize){
        List<List<Integer>> chunks = new ArrayList<>();
        for(int i=0;i<list.size();i +=chunkSize){
            int end = Math.min(list.size(),i+chunkSize);
            chunks.add(new ArrayList<>(list.subList(i,end)));
        }
        return chunks;
    }

}
