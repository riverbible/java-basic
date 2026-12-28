package ex08;

public abstract class Drink {
    protected final String name;
    protected final int price;

    Drink(String name, int price) {
        this.name = name;
        this.price = price;
    }

    abstract String recipe();

    String info() {
        return name + " " + price + "원";
    }
}

class Coffee extends Drink {
    private final int shots;
    private final boolean iced;

    Coffee(String name, int price, int shots, boolean iced) {
        super(name, price);
        this.shots = shots;
        this.iced = iced;
    }

    @Override
    String recipe() {
        String base = iced ? "얼음" : "물";
        return "에스프레소" + shots + "샷 + " + base;
    }

}

class Tea extends Drink {
    Tea(String name, int price) {
        super(name, price);
    }

    @Override
    String recipe() {
        return "찻잎 뜨거운 물";
    }

    @Override
    String info() {
        return "[티]" + super.info();
    }
}