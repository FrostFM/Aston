package com.homework.lesson_5.Task_2;

import java.util.*;

public class Telephone_Directory {
    private Map<String, List<String>> directory;

    public Telephone_Directory() {
        directory = new HashMap<>();
    }

    public void add(String surname, String numberPhone) {
        directory.computeIfAbsent(surname, k -> new ArrayList<>()).add(numberPhone);
    }

    public List<String> get(String surname) {
        return directory.getOrDefault(surname, Collections.emptyList());
    }
}
