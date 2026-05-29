package org.indivaragroup.exam.method.collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ExampleRemoveIf {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6));

        // CARA LAMA
        Iterator<Integer> it = numbers.iterator();
        while (it.hasNext()) {
            if (it.next() % 2 == 0) {
                it.remove();
            }
        }
        System.out.println(numbers); // [1, 3, 5]

        // CARA BARU
        numbers.removeIf(number -> number % 2 == 0);
        System.out.println(numbers);
    }
}
