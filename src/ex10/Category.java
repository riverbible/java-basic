package ex10;

enum Category {
    COFFEE("커피"),
    TEA("차"),
    DESSERT("디저트"),
    ICECREAM("아이스크림");

    private final String label;

    Category(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
