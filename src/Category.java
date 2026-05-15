public enum Category {
    JEDYNKI (0, "Jedynki"),
    DWOJKI (1, "Dwójki"),
    TROJKI (2, "Trójki"),
    CZWORKI (3, "Czwórki"),
    PIATKI (4, "Piątki"),
    SZOSTK (5, "Szóstki"),
    TRZY_JEDNAKOWE (6, "Trzy jednakowe"),
    CZTERY_JEDNAKOWE (7, "Cztery jednakowe"),
    FULL (8, "Full (Trójka i para)"),
    MALY_STRIT (9, "Mały strit (np, 2-3-4-5)"),
    DUZY_STRIT (10, "Duży strit (np, 1-2-3-4-5"),
    GENERAL (11, "Generał (pięć jednakowych)"),
    SZANSA (12, "Szansa");

    public final int index;
    public final String name;

    Category(int index, String name) {
        this.index = index;
        this.name = name;
    }
}
