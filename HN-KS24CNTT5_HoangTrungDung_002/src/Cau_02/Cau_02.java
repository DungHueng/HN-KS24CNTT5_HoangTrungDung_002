package Cau_02;

import java.util.LinkedHashMap;
import java.util.Map;

public class Cau_02 {
    private String input;
    private Map<String, Integer> map;

    public Cau_02(String input) {
        this.input = input;
        this.map = new LinkedHashMap<>();
    }

    public boolean isValid() {
        return input != null && !input.trim().isEmpty();
    }

    public void process() {
        String[] words = input.split("\\s+");
        for (String word : words) {
            if (map.containsKey(word)) {
                map.put(word, map.get(word) + 1);
            }
            else {
                map.put(word, 1);
            }
            input = input.toLowerCase().replaceAll("[^\\p{L}\\p{N}]", "");
        }
    }

    public void display() {
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getValue() + " ký tự: " + "[" + entry.getKey() + "]");
        }
    }
}
