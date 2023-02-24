/**
 * The Java class Item is used to store information of "Items" or better explained, Items sold in the auction.
 * It includes information about the lot number of item, buyer name, price of item, year item was sold and type of item.
 */
public class Item {
    private long LotNumber;
    private String BuyerName;
    private double Price;
    private int YearSold;
    private String ItemType; // Antique furniture, painting, or sculpture.

    /**
     *
     * @param LotNumber refers to the lot number of the item.
     * @param BuyerName refers to the buyer name.
     * @param Price refers to the price of the item.
     * @param YearSold refers to the year item was sold.
     * @param ItemType refers to whether the item is an antique furniture, painting or sculpture.
     */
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

    /**
     * The below function is used to allow user to retrieve information about the items that has been input into the
     * system.
     * @return
     */
    public String toString() {
        return "Item Lot Number: " + LotNumber + "\nName of Buyer: " + BuyerName + "\nPrice Item was Sold: " + Price
                + "\nYear which Item was Sold: " + YearSold + "\nItem Type: " + ItemType;
    }


}
