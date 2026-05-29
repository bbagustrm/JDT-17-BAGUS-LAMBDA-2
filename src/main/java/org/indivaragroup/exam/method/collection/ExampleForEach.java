package org.indivaragroup.exam.method.collection;

import java.util.List;

public class ExampleForEach {
    public static void main(String[] args) {
        List names = List.of("Budi", "Citra", "Dani");

        names.forEach(name -> System.out.println("Halo, " + name));

        names.forEach(System.out::println);
        // minusnya tidak bisa modifikasi

    }
}
