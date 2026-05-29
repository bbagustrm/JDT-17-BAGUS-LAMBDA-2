package org.indivaragroup.exam.method.collection;

import java.util.HashMap;
import java.util.Map;

public class ExampleForEachMap {
    public static void main(String[] args) {
        Map<String, Integer> scores = new HashMap<>();
        scores.put("Budi", 85);
        scores.put("Citra", 92);
        scores.put("Dani", 78);

        // DULU
        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        // BARU
        scores.forEach((name, score) -> {
            if(score > 90){
                System.out.println(name + " = " + score);
            }
        });


    }
}
