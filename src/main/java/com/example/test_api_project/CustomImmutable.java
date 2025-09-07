package com.example.test_api_project;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class CustomImmutable {

    private final int id;
    private final String str;
    private  final Map<String,String> data;

    public CustomImmutable(int id, String str, Map<String, String> data) {
        this.id = id;
        this.str = str;
        this.data = Collections.unmodifiableMap(new HashMap<>(data));
    }

    public int getId() {
        return id;
    }

    public String getStr() {
        return str;
    }

    public Map<String, String> getData() {
        return data;
    }
}
