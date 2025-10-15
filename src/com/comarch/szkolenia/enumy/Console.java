package com.comarch.szkolenia.enumy;

public enum Console {
    PLAYSTATION_5("Sony", "PlayStation 5", 2020, "AMD Radeon RDNA 2"),
    XBOX_SERIES_X("Microsoft", "Xbox Series X", 2020, ";AMD Radeon RDNA 2"),
    NINTENDO_SWITCH("Nintendo", "Nintendo Switch", 2017, "NVIDIA Custom Tegra"),
    PLAYSTATION_4("Sony", "PlayStation 4", 2013, "AMD Radeon GCN"),
    XBOX_ONE("Microsoft", "Xbox One", 2013, "AMD Radeon GCN");

    private String brand;
    private String model;
    private int releaseYear;
    private String gpu;

    Console(String brand, String model, int releaseYear, String gpu) {
        this.brand = brand;
        this.model = model;
        this.releaseYear = releaseYear;
        this.gpu = gpu;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public String getGpu() {
        return gpu;
    }

    public void setGpu(String gpu) {
        this.gpu = gpu;
    }
}
