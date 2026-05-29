package org.indivaragroup.task.util;


public class PropertyFormatter {

    public static String formatRupiah(double price) {
        return "Rp " + String.format("%,.0f", price).replace(',', '.');
    }

    public static String statusProperty(boolean sold) {
        return sold ? "Sold" : "Not Sold";
    }

}
