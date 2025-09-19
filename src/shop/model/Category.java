package shop.model;

public enum Category {
    ELECTRONICS("Электроника"),
    BOOKS("Книги"),
    CLOTHING("Одежда"),
    FOOD("Еда"),
    SPORTS("Спорт");

    private final String displayName;

    Category(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
