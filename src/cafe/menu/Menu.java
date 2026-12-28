package cafe.menu;

public class Menu {
    private static int count = 0;
    private final String name;
    private final int price;

    public Menu(String name, int price) {
        this.name = name;
        this.price = price;
        count++;
    }

    public static int getCount() {
        return count;
    }

    public String info() {
        return name + " " + price + "원";
    }
}
