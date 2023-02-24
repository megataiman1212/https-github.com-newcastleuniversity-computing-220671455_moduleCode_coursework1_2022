import java.util.ArrayList;
import java.util.List;


public class AuctionHouse {
    private String AuctionHouseName;
    private List<Item> ItemsSold;

    public AuctionHouse(String AuctionHouseName) {
        this.AuctionHouseName = AuctionHouseName;
        this.ItemsSold = new ArrayList<>();
    }
    public void addItemsSold(Item item) {
        ItemsSold.add(item);
    }
    public String getAuctionHouseName() {
        return AuctionHouseName;
    }
    public List<Item> getItemsSold() {
        return ItemsSold;
    }
    public Item getHighestPriceItem() {
        Item HighestPriceItem = null;
        double HighestPrice = 0.0;
        for (Item item : ItemsSold) {
            if (item.getPrice() > HighestPrice) {
                HighestPrice = item.getPrice();
                HighestPriceItem = item;
            }
        }
        return HighestPriceItem;
    }
    public double getAveragePriceofGivenYear(int Year) {
        double TotalItemPrice = 0.0;
        int AmountofItems = 0;
        for (Item item : ItemsSold) {
            if (item.getYearSold() == Year) {
                TotalItemPrice += item.getPrice();
                AmountofItems++;
            }
        }
        if (AmountofItems == 0) {
            return 0.0;
        }
        return TotalItemPrice/AmountofItems;
    }
    public List<Item> getItemswithPriceGreaterThan(double price) {
        List<Item> ItemswithPriceGreaterThan = new ArrayList<>();
        for (Item item : ItemsSold) {
            if (item.getPrice() > price) {
                ItemswithPriceGreaterThan.add(item);
            }
        }
        return ItemswithPriceGreaterThan;
    }
}