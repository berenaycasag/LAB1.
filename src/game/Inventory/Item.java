package game.Inventory;

public class Item {
    private final String name;
    private final String genre;
    private int stockCount;
    private final String serialCode;
    public Item(String name, String genre, int stockCount, String serialCode) {
        this.name = name;
        this.genre = genre;
        this.stockCount = stockCount;
        this.serialCode = serialCode;
    }
    public String getName() {
        return name;
    }
    public String getGenre() {
        return genre;
    }
    public int getStockCount() {
        return stockCount;
    }
    String getSerialCode() {
        return serialCode;
    }
    private boolean isAvailable(int quantity) {
        return stockCount  >= quantity;
    }
    public void sell(int quantity) {
        if (isAvailable(quantity)) {
            stockCount = stockCount - quantity;
            System.out.println("Sold " + quantity + " copy/copies of " + name + ". Remaining stock: " + stockCount);
        } else {
            System.out.println("WARNING: Not enough stock for " + name + ". Requested: " + quantity + ", Available: " + stockCount);
        }
    }
}