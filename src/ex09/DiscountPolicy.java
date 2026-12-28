package ex09;

interface DiscountPolicy {
    int discount(int price);
}

class NoDiscount implements DiscountPolicy {
    public int discount(int price) {
        return 0;
    }
}

class StempDiscount implements DiscountPolicy {
    public int discount(int price) {
        return 1000;
    }
}

class StudentDiscount implements DiscountPolicy {
    public int discount(int price) {
        return price * 10 / 100;
    }
}

class OrderService {
    private final DiscountPolicy policy;

    OrderService(DiscountPolicy policy) {
        this.policy = policy;
    }

    int pay(int price) {
        return price - policy.discount(price);
    }
}