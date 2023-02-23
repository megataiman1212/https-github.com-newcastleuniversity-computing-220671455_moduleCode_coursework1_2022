import java.util.ArrayList;
import java.util.List;
public class Reporting {
    private List<AuctionHouse> AuctionHouses;

    public Reporting(List<AuctionHouse> AuctionHouses) {
        this.AuctionHouses = AuctionHouses;
    }
    public Item getLargestPriceItem() {
        Item LargestPriceItem = null;
        double LargestPrice = 0.0;
        for (AuctionHouse auctionHouse : AuctionHouses) {
            for (Item item : auctionHouse.getItemsSold()) {
                if (item.getPrice() > LargestPrice) {
                    LargestPriceItem = item;
                    LargestPrice = item.getPrice();
                }
            }
        }
        return LargestPriceItem;
    }
}

//Define a Java class Reporting, which holds information about all auction houses. Include methods to
//return:
// The Item with the largest price ever recorded.
// The AuctionHouse with the largest average price for a given year.
// A list of all Items sold with price greater than a given amount of money.
