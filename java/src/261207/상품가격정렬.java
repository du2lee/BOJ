import java.util.*;

public class 상품가격정렬 {
    static class Product {
        String name;
        int price;

        Product(String name, int price) {
            this.name = name;
            this.price = price;
        }

        String getName(){
            return name;
        }

        int getPrice(){
            return price;
        }
    }

    static String[] solution(String[] names, int[] prices) {
        // 상품을 가격 오름차순으로 정렬하고, 가격이 같으면 이름 오름차순으로 정렬해 상품명을 반환해.
        
        List<Product> products = new ArrayList<>();
        List<String> answer = new ArrayList<>();

        int len = names.length;

        for(int i = 0 ; i < len; i++){
            products.add(new Product(names[i], prices[i]));
        }

        // 정렬
        products.sort((a, b) -> {
            int compare = Integer.compare(a.getPrice(), b.getPrice());
            if(compare != 0)
                return compare;
            return a.getName().compareTo(b.getName());
        });

        for(int i = 0 ; i < len; i++){
            answer.add(products.get(i).getName());
        }

        return answer.toArray(new String[0]);
    }

    static void run(String[] names, int[] prices, String[] expected) {
        String[] actual = solution(names, prices);
        System.out.println(
            "결과: " + Arrays.toString(actual)
            + " / 기대값: " + Arrays.toString(expected)
        );
    }

    public static void main(String[] args) {
        run(
            new String[]{"Latte", "Americano", "Mocha", "Tea"},
            new int[]{4500, 3000, 4500, 3000},
            new String[]{"Americano", "Tea", "Latte", "Mocha"}
        );
    }
}