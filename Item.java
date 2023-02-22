public class Item {
    long LotNumber;
    String BuyerName;
    double Price;
    int YearSold;
    String ItemType; // Antique furniture, painting, sculpture, etc.


    public Item(long LotNumber, String BuyerName, double Price, int YearSold, String ItemType) {
        this.LotNumber = LotNumber;
        this.BuyerName = BuyerName;
        this.Price = Price;
        this.YearSold = YearSold;
        this.ItemType = ItemType;
    }
}