package org.indivaragroup;


import org.indivaragroup.exam.method.reference.Printer;
import org.indivaragroup.exam.method.reference.StringHelper;
import org.indivaragroup.task.data.PropertyDataProvider;
import org.indivaragroup.task.model.PropertyAsset;
import org.indivaragroup.task.service.PropertyService;
import org.indivaragroup.task.util.PropertyFormatter;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {

//        Function<String, String > upperLambda = value -> StringHelper.toUpperCase(value);
//        Predicate<String> isLongLambda = value -> StringHelper.isLong(value);
//
//        System.out.println(upperLambda.apply("hello"));
//        System.out.println(isLongLambda.test("hi"));
//
//        // STATIC
//        Function<String, String> upperMethodReference = StringHelper::toUpperCase;
//        Predicate<String> isLongMethodReference = StringHelper::isLong;
//        System.out.println(upperMethodReference.apply("hello"));
//        System.out.println(isLongMethodReference.test("hi"));
//
//        // NON STATIC
//        Printer printer = new Printer("INFO"); // buat object dulu
//
//        Consumer<String> log1 = (msg) -> printer.print(msg);
//
//        Consumer<String> log2 = printer::print;
//
//        log1.accept("Aplikasi dimulai");
//        log2.accept("Proses selesai");
//
//
//
//        List<String> names = List.of("Budi", "Citra", "Dani", "Eka");
//
//        // 1. Static method reference
//        names.stream()
//                .map(StringHelper::toUpperCase)
//                .forEach(System.out::println);
//        // Output: BUDI, CITRA, DANI, EKA
//
//        // 2. Instance method reference dari parameter
//        names.stream()
//                .map(String::toLowerCase)
//                .forEach(System.out::println);
//        // Output: budi, citra, dani, eka
//
//        // 3. Constructor reference
//        Function<String, StringBuilder> create = StringBuilder::new;
//        StringBuilder sb = create.apply("Hello");
//        System.out.println(sb);  // Output: Hello


        System.out.println("TASK 1: Tampilkan Semua Property (forEach + Method Reference)");
        List<PropertyAsset> listProperties =new ArrayList<>(PropertyDataProvider.getProperties());
        PropertyService propertyService = new PropertyService();

        listProperties.forEach(System.out::println);


        System.out.println();
        System.out.println();
        System.out.println();

        System.out.println("TASK 2: Filter Property yang Belum Terjual (removeIf + Lambda)");
        List<PropertyAsset> listPropertiesTask2 = new ArrayList<>(listProperties);
        listPropertiesTask2.removeIf(propertyAsset -> !propertyAsset.isSold());
        listPropertiesTask2.forEach(System.out::println);

        System.out.println();
        System.out.println();
        System.out.println();

        System.out.println("TASK 3: Sorting Property Berdasarkan Harga (sort + Method Reference)");
        // asc
        listProperties.sort(Comparator.comparingDouble(PropertyAsset::getPrice));
        listProperties.forEach(System.out::println);
        System.out.println();
        // desc
        listProperties.sort(Comparator.comparingDouble(PropertyAsset::getPrice).reversed());
        listProperties.forEach(System.out::println);

        System.out.println();
        System.out.println();
        System.out.println();

        System.out.println("TASK 4: Filter Property dengan Stream + Predicate (Lambda di Collection)");

        System.out.println("- Filter property tipe RUMAH saja");
        List<PropertyAsset> houseProperties = propertyService.getHouseTypeProperties(listProperties);
        houseProperties.forEach(System.out::println);

        System.out.println();

        System.out.println("- Filter property di lokasi \"Bekasi Selatan\"");
        List<PropertyAsset> southBekasiProperties = propertyService.getPropertiesBySouthBekasi(listProperties);
        southBekasiProperties.forEach(System.out::println);

        System.out.println();

        System.out.println("- Filter property harga di bawah 1 Milyar");
        List<PropertyAsset> cheapProperties = propertyService.getPropertiesUnderOneBillion(listProperties);
        cheapProperties.forEach(System.out::println);

        System.out.println();

        System.out.println("- Filter property yang luas tanah > 100m² DAN belum terjual** (gabungkan Predicate dengan `.and()`)\n");
        List<PropertyAsset> largeUnsoldProperties = propertyService.getLargeUnsoldProperties(listProperties);
        largeUnsoldProperties.forEach(System.out::println);
        System.out.println();

        System.out.println();
        System.out.println();
        System.out.println();

        System.out.println("TASK 5: Transformasi Data dengan map + Method Reference");

        System.out.println("- Ambil semua **nama property** saja dari list → `stream().map(PropertyAsset::getNamaProperty)`");
        List<String> propertyNames = propertyService.getAllPropertyNames(listProperties);
        propertyNames.forEach(System.out::println);

        System.out.println();

        System.out.println("- Ubah semua nama property menjadi **UPPERCASE** → gunakan `String::toUpperCase`");
        List<String> propertyNamesUpper = propertyService.getAllPropertyNamesUpperCase(listProperties);
        propertyNamesUpper.forEach(System.out::println);

        System.out.println();

        System.out.println("- Ambil semua **harga** dan format ke Rupiah → buat static method `formatRupiah(double harga)` lalu gunakan method reference");
        List<String> formattedPrices = propertyService.getAllFormattedPrices(listProperties);
        formattedPrices.forEach(System.out::println);

        System.out.println();
        System.out.println();
        System.out.println();

        System.out.println("TASK 6: Hitung Total Nilai Assets");

        System.out.println("- Hitung **total harga semua property** yang belum terjual");
        double totalUnsold = propertyService.getTotalUnsoldPropertyValue(listProperties);
        System.out.println("  " + PropertyFormatter.formatRupiah(totalUnsold));

        System.out.println();

        System.out.println("- Hitung **rata-rata harga property** per tipe (RUMAH, APARTEMEN, RUKO, TANAH)");
        propertyService.getAveragePriceByType(listProperties);

        System.out.println();
        System.out.println();
        System.out.println();

        System.out.println("TASK 7: Grouping dengan Collectors");

        System.out.println("- **Group property berdasarkan tipe** → `Collectors.groupingBy(PropertyAsset::getTipeProperty)`");
        Map<String, List<PropertyAsset>> groupedByType = propertyService.groupByType(listProperties);
        groupedByType.forEach((type, properties) -> {
            System.out.println("  Tipe " + type + ":");
            properties.forEach(PropertyAsset::print);
        });

        System.out.println();

        System.out.println("- **Group property berdasarkan lokasi** dan hitung jumlah per lokasi");
        Map<String, Long> countByLocation = propertyService.countByLocation(listProperties);
        countByLocation.forEach((location, count) -> System.out.println("  " + location + ": " + count + " property"));

        System.out.println();

        System.out.println("- Group property berdasarkan status terjual/belum** dan tampilkan masing-masing");
        Map<Boolean, List<PropertyAsset>> groupedByStatus = propertyService.groupBySoldStatus(listProperties);

        System.out.println("Sudah Terjual:");
        groupedByStatus.getOrDefault(true, List.of()).forEach(PropertyAsset::print);
        System.out.println();

        System.out.println("Belum Terjual:");
        groupedByStatus.getOrDefault(false, List.of()).forEach(PropertyAsset::print);

        System.out.println();
        System.out.println();
        System.out.println();

        System.out.println("TASK 8: Constructor Reference + Supplier");

        System.out.println("- `Supplier<PropertyAsset>` menggunakan **constructor reference** → `PropertyAsset::new");
        Supplier<PropertyAsset> supplier = propertyService.getPropertySupplier();
        PropertyAsset propertyDariSupplier = supplier.get();
        propertyDariSupplier.print();

        System.out.println();

        System.out.println("- Buat method `buatPropertyBaru(Supplier<PropertyAsset> supplier)` yang membuat object baru dari supplier");
        PropertyAsset propertyBaru = propertyService.createNewProperty();
        propertyBaru.print();

        System.out.println();

        System.out.println("- Gunakan `Function<String, PropertyAsset>` dengan constructor yang menerima parameter ID");
        PropertyAsset propertyDariId = propertyService.createPropertyById("P09");
        propertyDariId.print();

        System.out.println();
        System.out.println();
        System.out.println();

        System.out.println("TASK 9: Custom Comparator dengan Method Reference");

        System.out.println("- 9.1 Sort by Lokasi (asc) lalu Harga (desc):");
        List<PropertyAsset> sortedByLocationPrice = propertyService.sortByLocationThenPriceDesc(listProperties);
        sortedByLocationPrice.forEach(PropertyAsset::print);

        System.out.println();

        System.out.println("- 9.2 Sort by Tipe (asc) lalu Tahun Dibangun (desc):");
        List<PropertyAsset> sortedByTypeYear = propertyService.sortByTypeThenYearDesc(listProperties);
        sortedByTypeYear.forEach(PropertyAsset::print);

        System.out.println();
        System.out.println();
        System.out.println();

        System.out.println("TASK 10: Reporting Final");
        propertyService.generateReport(listProperties);
    }
}