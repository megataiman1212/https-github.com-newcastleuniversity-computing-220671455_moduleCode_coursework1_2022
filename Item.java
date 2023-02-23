public class  Item {
    private long LotNumber;
    private String BuyerName;
    private double Price;
    private int YearSold;
    private String ItemType; // Antique furniture, painting, sculpture, etc.


    public Item(long LotNumber, String BuyerName, double Price, int YearSold, String ItemType) {
        this.LotNumber = LotNumber;
        this.BuyerName = BuyerName;
        this.Price = Price;
        this.YearSold = YearSold;
        this.ItemType = ItemType;
    }
    public long getLotNumber() {

        return LotNumber;
    }
    public String getBuyerName() {

        return BuyerName;
    }
    public double getPrice() {

        return Price;
    }
    public int getYearSold() {

        return YearSold;
    }
    public String getItemType() {

        return ItemType;
    }
    public void setLotNumber(long LotNumber) {

        this.LotNumber = LotNumber;
    }
    public void setBuyerName(String BuyerName) {

        this.BuyerName = BuyerName;
    }
    public void setPrice(double Price) {

        this.Price = Price;
    }
    public void setYearSold(int YearSold) {

        this.YearSold = YearSold;
    }
    public void setItemType(String ItemType) {

        this.ItemType = ItemType;
    }
    public String toString() {
        return "Item Lot Number: " + LotNumber + "\nName of Buyer: " + BuyerName + "\nPrice Item was Sold: " + Price
                + "\nYear which Item was Sold: " + YearSold + "\nItem Type: " + ItemType;
    }


}
