package com.ac667.day_2;

import java.util.*;

public class GroupAnagrams {
    public List<List<String>> groupAnagrams(String[] strs){
        HashMap<String, List<String>> groups = new HashMap<>();

        for(String i:strs){
            char[] arrs = i.toCharArray();

            Arrays.sort(arrs);
            String sortedStr = new String(arrs);

            groups.computeIfAbsent(sortedStr, k -> new ArrayList<>()).add(i);
        }

        List<List<String>> result = new ArrayList<>(groups.values());

        return result;
    }
}
