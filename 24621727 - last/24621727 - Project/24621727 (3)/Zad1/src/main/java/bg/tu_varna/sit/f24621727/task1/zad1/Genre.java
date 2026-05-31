package bg.tu_varna.sit.f24621727.task1.zad1;

public enum Genre {
    FANTASY("Фантастика"),
    CRIME("Криминален"),;

    private final String displayName;

    Genre(String displayName){
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
