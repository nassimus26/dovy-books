public record Item(String sku, String name, int available) {
    public Item withAvailable(int n) { return new Item(sku, name, n); }
}

public record Reservation(String sku, int quantity) {}

public class UnknownSkuException extends RuntimeException {
    public UnknownSkuException(String sku) { super("unknown SKU " + sku); }
}

public class OutOfStockException extends RuntimeException {
    private final int available;
    public OutOfStockException(String sku, int available, int wanted) {
        super("only " + available + " of " + sku + " left, " + wanted + " wanted");
        this.available = available;
    }
    public int available() { return available; }
}

public interface StockRepository {
    Optional<Item> find(String sku);
    void save(Item item);
    List<Item> all();
}

public class MemoryStock implements StockRepository {
    private final Map<String, Item> bySku = new LinkedHashMap<>();
    public Optional<Item> find(String sku) { return Optional.ofNullable(bySku.get(sku)); }
    public void save(Item item) { bySku.put(item.sku(), item); }
    public List<Item> all() { return List.copyOf(bySku.values()); }
}

public class InventoryService {
    private final StockRepository repo;

    public InventoryService(StockRepository repo) { this.repo = repo; }

    public Reservation reserve(String sku, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("quantity must be positive, got " + quantity);
        }
        Item item = repo.find(sku).orElseThrow(() -> new UnknownSkuException(sku));
        if (item.available() < quantity) {
            throw new OutOfStockException(sku, item.available(), quantity);
        }
        repo.save(item.withAvailable(item.available() - quantity));
        return new Reservation(sku, quantity);
    }

    public List<Item> lowStock(int threshold) {
        return repo.all().stream()
            .filter(i -> i.available() < threshold)
            .sorted(Comparator.comparingInt(Item::available))
            .toList();
    }
}
