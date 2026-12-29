package ex10;

record Menu(String name, int price, Category category) {
    Menu {
        if (price < 0) throw new IllegalArgumentException("가격 오류: " + price);
    }

    String info() {
        return "[" + category.getLabel() + "]" + name + " " + price + "원";
    }

    Menu withPrice(int newPrice) {
        return new Menu(name, newPrice, category);
    }

    static Menu coffee(String name, int price) {
        return new Menu(name, price, Category.COFFEE);
    }
}
