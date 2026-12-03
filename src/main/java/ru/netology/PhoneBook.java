package ru.netology;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class PhoneBook {
    private final TreeMap<String, String> nameToNumber = new TreeMap<>();
    private final Map<String, String> numberToName = new HashMap<>();

    public int add(String name, String number) {
        if (nameToNumber.containsKey(name)) {
            return nameToNumber.size();
        }
        nameToNumber.put(name, number);
        numberToName.put(number, name);
        return nameToNumber.size();
    }

    public String findByNumber(String number) {
        return null;
    }
    public String findByName(String name) {
        return nameToNumber.get(name);     // O(log n), без полного перебора
    }
    public void printAllNames() {

        for (String name : nameToNumber.keySet()) {
            System.out.println(name);
        }
    }

}