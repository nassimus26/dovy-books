record Order(int id, String customer, int total, boolean paid) {}

int paid = orders.stream()
    .filter(Order::paid)
    .mapToInt(Order::total)
    .sum();
List<Integer> top = orders.stream()
    .sorted(Comparator.comparingInt(Order::total).reversed())
    .limit(2)
    .map(Order::id)
    .toList();
