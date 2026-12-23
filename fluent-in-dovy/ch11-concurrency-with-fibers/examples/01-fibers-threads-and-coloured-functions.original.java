// Java 21, virtual threads
try (var exec = Executors.newVirtualThreadPerTaskExecutor()) {
    Future<Integer> price = exec.submit(() -> fetchPrice("dovy-mug"));
    Future<Integer> stock = exec.submit(() -> fetchStock("dovy-mug"));
    System.out.println("price " + price.get() + ", stock " + stock.get());
}
