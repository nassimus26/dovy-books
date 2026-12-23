class InventoryServiceTest {
    MemoryStock repo = new MemoryStock();
    InventoryService service = new InventoryService(repo);

    @Test void reservationLowersStock() {
        repo.save(new Item("K-1", "kettle", 5));
        assertEquals(new Reservation("K-1", 3), service.reserve("K-1", 3));
        assertEquals(2, repo.find("K-1").orElseThrow().available());
    }

    @Test void outOfStockIsRefused() {
        repo.save(new Item("T-2", "teapot", 2));
        var e = assertThrows(OutOfStockException.class, () -> service.reserve("T-2", 10));
        assertEquals(2, e.available());
    }
}
