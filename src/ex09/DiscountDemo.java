package ex09;

public class DiscountDemo {
    public static void main(String[] args) {
        DiscountPolicy[] policies = {
                new NoDiscount(),
                new StempDiscount(),
                new StudentDiscount()
        };

        for (DiscountPolicy p:policies){
            OrderService service = new OrderService(p);

            System.out.println(p.getClass().getSimpleName());
        }

        OrderService halfPrice = new OrderService(price -> price/2);
        System.out.println("반값행사"+halfPrice.pay(5000)+"원");
    }
}
