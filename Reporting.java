import java.util.ArrayList;
import java.util.List;

public class Reporting {
    private List<AuctionHouse> AuctionHouses;


    public Reporting(List<AuctionHouse> AuctionHouses) {

        this.AuctionHouses = AuctionHouses;
    }

    /**
     *
     * @return
     */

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
    public AuctionHouse getAuctionHouseWithLargestAveragePrice(int Year) {
        AuctionHouse AuctionHouseWithLargestAveragePrice = null;
        double LargestAveragePrice = 0.0;
        for (AuctionHouse auctionHouse : AuctionHouses) {
            double AveragePrice = auctionHouse.getAveragePriceofGivenYear(Year);
            if (AveragePrice > LargestAveragePrice) {
                LargestAveragePrice = AveragePrice;
                AuctionHouseWithLargestAveragePrice = auctionHouse;
            }
        }
        return AuctionHouseWithLargestAveragePrice;
    }
    public List<Item> getItemsWithPriceGreaterThan(double Price) {
        List<Item> ItemsWithPriceGreaterThan = new ArrayList<>();
        for (AuctionHouse auctionHouse : AuctionHouses) {
            ItemsWithPriceGreaterThan.addAll(auctionHouse.getItemswithPriceGreaterThan(Price));
        }
        return ItemsWithPriceGreaterThan;
    }
}