package ex12;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Streams {
    public static void main(String[] args) {

        List<Product> products = List.of(
                new Product("키보드", 45000, "전자"),
                new Product("마우스", 30000, "전자"),
                new Product("머그컵", 5000, "생활"),
                new Product("볼펜", 1000, "문구"),
                new Product("접시", 7000, "생활")
        );

        List<String> electronicNames = products.stream()
                .filter(p -> p.category().equals("전자"))
                .map(Product::name)
                .toList();

        System.out.println(electronicNames);

        int total = products.stream().mapToInt(Product::price).sum();

        System.out.println("총합계: " + total);

        List<Product> sortedH = products.stream()
                .sorted(Comparator.comparingInt(Product::price).reversed())
                .toList();

        List<Product> sortedR = products.stream()
                .sorted(Comparator.comparingInt(Product::price))
                .toList();

        System.out.println("가장 비싼 상품 : " + sortedH.get(0).name());
        System.out.println("가장 싼 상품 : " + sortedR.get(0).name());

        boolean hasCheap = products.stream().anyMatch(p -> p.price() < 10000);
        System.out.println("10000원 미만 있음? " + hasCheap);

        List<ProductResponse> responses = products.stream()
                .map(p -> new ProductResponse(p.name(), p.price() + "원"))
                .toList();

        responses.forEach(System.out::println);

        Map<String, List<Product>> byCategory = products.stream()
                .collect(Collectors.groupingBy(Product::category));

        System.out.println("전자 개수 : " + byCategory.get("전자").size());
        System.out.println("생활 개수 : " + byCategory.get("생활").size());
        System.out.println("문구 개수 : " + byCategory.get("문구").size());

        System.out.println("1쪽" + page(products, 0, 2));
        System.out.println("2쪽" + page(products, 1, 2));
        System.out.println("3쪽" + page(products, 2, 2));
    }

    static List<String> page(List<Product> products, int page, int size) {
        return products.stream()
                .sorted(Comparator.comparingInt(Product::price))
                .skip((long) page * size)
                .limit(size)
                .map(Product::name)
                .toList();
    }
}
