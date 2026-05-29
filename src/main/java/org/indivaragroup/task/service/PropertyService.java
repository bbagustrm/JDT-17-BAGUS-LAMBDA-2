package org.indivaragroup.task.service;

import org.indivaragroup.task.model.PropertyAsset;
import org.indivaragroup.task.util.PropertyFormatter;

import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class PropertyService {

    public List<PropertyAsset> getHouseTypeProperties(List<PropertyAsset> listProperty) {
        return listProperty.stream().filter(propertyAsset -> propertyAsset.getPropertyType().equals("RUMAH")).toList();
    }

    public List<PropertyAsset> getPropertiesBySouthBekasi(List<PropertyAsset> listProperty) {
        return listProperty.stream().filter(property -> property.getLocation().equals("Bekasi Selatan")).toList();
    }

    public List<PropertyAsset> getPropertiesUnderOneBillion(List<PropertyAsset> listProperty) {
        return listProperty.stream().filter(property -> property.getPrice() < 1_000_000_000d).toList();
    }

    public List<PropertyAsset> getLargeUnsoldProperties(List<PropertyAsset> listProperty) {
        Predicate<PropertyAsset> largeLand = propertyAsset -> propertyAsset.getLandArea() > 100;
        Predicate<PropertyAsset> notSold =  propertyAsset -> !propertyAsset.isSold();

        return listProperty.stream().filter(largeLand.and(notSold)).toList();
    }

    public List<String> getAllPropertyNames(List<PropertyAsset> listProperty) {
        return listProperty.stream().map(PropertyAsset::getPropertyName).toList();
    }

    public List<String> getAllPropertyNamesUpperCase(List<PropertyAsset> listProperty) {
        return listProperty.stream().map(PropertyAsset::getPropertyName).map(String::toUpperCase).toList();
    }

    public List<String> getAllFormattedPrices(List<PropertyAsset> listProperty) {
        return listProperty.stream().map(PropertyAsset::getPrice).map(PropertyFormatter::formatRupiah).toList();
    }

    public double getTotalUnsoldPropertyValue(List<PropertyAsset> listProperty) {
        return listProperty.stream().filter(propertyAsset -> !propertyAsset.isSold()).mapToDouble(PropertyAsset::getPrice).sum();
    }

    public void getAveragePriceByType(List<PropertyAsset> listProperty) {
        List<String> types = List.of("RUMAH", "APARTEMEN", "RUKO", "TANAH");

        types.forEach(type -> {
            double avg = listProperty.stream().filter(p -> p.getPropertyType().equals(type)).mapToDouble(PropertyAsset::getPrice).average().orElse(0);
            System.out.println("  " + type + ": " + PropertyFormatter.formatRupiah(avg));
        });
    }

    public Map<String, List<PropertyAsset>> groupByType(List<PropertyAsset> listProperty) {
        return listProperty.stream().collect(Collectors.groupingBy(PropertyAsset::getPropertyType));
    }

    public Map<String, Long> countByLocation(List<PropertyAsset> listProperty) {
        return listProperty.stream().collect(Collectors.groupingBy(PropertyAsset::getLocation, Collectors.counting()));
    }

    public Map<Boolean, List<PropertyAsset>> groupBySoldStatus(List<PropertyAsset> listProperty) {
        return listProperty.stream().collect(Collectors.groupingBy(PropertyAsset::isSold));
    }

    public Supplier<PropertyAsset> getPropertySupplier() {
        return PropertyAsset::new;
    }

    public PropertyAsset createNewProperty() {
        Supplier<PropertyAsset> supplier = PropertyAsset::new;
        return supplier.get();
    }

    public PropertyAsset createPropertyById(String id) {
        Function<String, PropertyAsset> function = PropertyAsset::new;
        return function.apply(id);
    }

    public List<PropertyAsset> sortByLocationThenPriceDesc(List<PropertyAsset> listProperty) {
        List<PropertyAsset> sorted = new ArrayList<>(listProperty);
        sorted.sort(
                Comparator.comparing(PropertyAsset::getLocation).thenComparing(Comparator.comparingDouble(PropertyAsset::getPrice).reversed())
        );
        return sorted;
    }

    public List<PropertyAsset> sortByTypeThenYearDesc(List<PropertyAsset> listProperty) {
        List<PropertyAsset> sorted = new ArrayList<>(listProperty);
        sorted.sort(
                Comparator.comparing(PropertyAsset::getPropertyType).thenComparing(Comparator.comparingInt(PropertyAsset::getYearBuilt).reversed())
        );
        return sorted;
    }

    public void generateReport(List<PropertyAsset> listProperty) {
        StringBuilder report = new StringBuilder();

        // Header
        report.append("========================================\n");
        report.append("LAPORAN ASSETS PROPERTY BEKASI REALTY GROUP\n");
        report.append("========================================\n");

        // Summary
        Map<Boolean, List<PropertyAsset>> groupedByStatus = groupBySoldStatus(listProperty);
        List<PropertyAsset> soldList = groupedByStatus.getOrDefault(true, List.of());
        List<PropertyAsset> availableList = groupedByStatus.getOrDefault(false, List.of());

        report.append("Total Property       : ").append(listProperty.size()).append("\n");
        report.append("Property Terjual     : ").append(soldList.size()).append("\n");
        report.append("Property Tersedia    : ").append(availableList.size()).append("\n");

        // Property tersedia sorted by harga
        report.append("\n--- PROPERTY TERSEDIA (Sorted by Harga) ---\n");
        List<PropertyAsset> availableSorted = availableList.stream()
                .sorted(Comparator.comparingDouble(PropertyAsset::getPrice))
                .toList();

        for (int i = 0; i < availableSorted.size(); i++) {
            PropertyAsset p = availableSorted.get(i);
            report.append((i + 1)).append(". [").append(p.getId()).append("] ")
                    .append(p.getPropertyName()).append(" | ")
                    .append(PropertyFormatter.formatRupiah(p.getPrice())).append("\n");
        }

        // Total nilai assets
        report.append("\n--- TOTAL NILAI ASSETS TERSEDIA ---\n");
        report.append("Total: ").append(PropertyFormatter.formatRupiah(getTotalUnsoldPropertyValue(listProperty))).append("\n");

        // Distribusi per lokasi
        report.append("\n--- DISTRIBUSI PER LOKASI ---\n");
        countByLocation(listProperty).forEach((location, count) ->
                report.append(location).append("\t: ").append(count).append(" property\n"));

        report.append("========================================");

        System.out.println(report);
    }
}
