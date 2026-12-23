Map<String, Integer> importPrices(Path file) throws ImportException {
    var prices = new LinkedHashMap<String, Integer>();
    List<String> lines;
    try {
        lines = Files.readAllLines(file);
    } catch (IOException e) {
        throw new ImportException("cannot read " + file + ": " + e.getMessage(), e);
    }
    for (int i = 0; i < lines.size(); i++) {
        String[] parts = lines.get(i).split(",");
        if (parts.length != 2) {
            throw new ImportException("line " + (i + 1) + ": expected name,price");
        }
        try {
            prices.put(parts[0], Integer.parseInt(parts[1].trim()));
        } catch (NumberFormatException e) {
            throw new ImportException("line " + (i + 1) + ": bad price " + parts[1], e);
        }
    }
    return prices;
}
