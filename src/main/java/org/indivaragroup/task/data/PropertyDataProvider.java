package org.indivaragroup.task.data;

import org.indivaragroup.task.model.PropertyAsset;

import java.util.List;

public class PropertyDataProvider {
    public static List<PropertyAsset> getProperties() {
        return List.of(
                new PropertyAsset("P01", "Rumah Cluster Emerald", "RUMAH", "Bekasi Timur", 1_200_000_000d, 120, 90, false, 2020),
                new PropertyAsset("P02", "Apartemen Grand Bekasi", "APARTEMEN", "Bekasi Barat", 650_000_000d, 0, 45, true, 2019),
                new PropertyAsset("P03", "Ruko Jalan Ahmad Yani", "RUKO", "Bekasi Selatan", 2_500_000_000d, 80, 160, false, 2018),
                new PropertyAsset("P04", "Tanah Kavling Jatibening", "TANAH", "Bekasi Timur", 800_000_000d, 200, 0, false, 0),
                new PropertyAsset("P05", "Rumah Minimalis Pekayon", "RUMAH", "Bekasi Selatan", 950_000_000d, 90, 70, true, 2021),
                new PropertyAsset("P06", "Apartemen Meikarta Tower B", "APARTEMEN", "Bekasi Barat", 450_000_000d, 0, 36, false, 2022),
                new PropertyAsset("P07", "Ruko Galaxy Bekasi", "RUKO", "Bekasi Utara", 3_100_000_000d, 100, 200, true, 2017),
                new PropertyAsset("P08", "Rumah Mewah Kemang Pratama", "RUMAH", "Bekasi Selatan", 4_500_000_000d, 300, 250, false, 2023)
        );
    }
}
