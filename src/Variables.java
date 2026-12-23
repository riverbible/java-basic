public class Variables {
    public static void main(String[] args) {
        String name = "아메리카노";
        char size = 'S';
        size = 'L';
        int price = 4500;
        double rating = 4.7;
        long totalSales = 3_000_000_000L;
        boolean iced = true;
        var shop = "루나 카페";
        final int TAX_RATE = 10;

//        System.out.println(shop+" / "+name + " size: " + size + " ice?" + iced);
//        System.out.println("가격: " + price + "원");
//        System.out.println("평점: " + rating);
//        System.out.println("누적 매출: " + totalSales);

//        System.out.println(7 / 2);
//        System.out.println(7 / 2.0);
//        int half = price / 2;
//        System.out.println("반값 " + half);
//        System.out.println("세금 " + price * TAX_RATE / 100 + "원");

        double d = price;
        int back = (int) 4.99;
        System.out.println(d + " " + back);

        int fromText = Integer.parseInt("3000");
        System.out.println(fromText);
        String toText = String.valueOf(price);
        System.out.println(toText + 1000);
    }
}
