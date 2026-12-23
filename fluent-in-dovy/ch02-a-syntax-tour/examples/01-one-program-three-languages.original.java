import java.util.List;

public class Report {
    record Order(String customer, double amount, boolean paid) {}

    static List<String> bigUnpaid(List<Order> orders, double limit) {
        return orders.stream()
                .filter(o -> !o.paid() && o.amount() > limit)
                .map(Order::customer)
                .toList();
    }

    public static void main(String[] args) {
        var orders = List.of(
                new Order("Ada", 120.0, false),
                new Order("Grace", 40.0, false),
                new Order("Linus", 300.0, true),
                new Order("Barbara", 75.5, false));
        var names = bigUnpaid(orders, 50.0);
        System.out.println(names.size() + " unpaid orders over 50: " + names);
        double total = 0.0;
        for (var o : orders) {
            if (!o.paid()) {
                total += o.amount();
            }
        }
        System.out.println("owed: " + total);
    }
}
