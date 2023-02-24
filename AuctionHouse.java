/**
 * The below import statements are used to enable lists to be used when storing information about many items, and not
 * only a singular item.
 */

import java.util.ArrayList;
import java.util.List;

/**
 * The class AuctionHouse refers to the auction house associated with items and stores information about the auction
 * house name and the list of items sold.
 *
 * It also holds methods to be used in the Reporting class and ReportingIO class.
 */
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

    /**
     * The method 'getHighestPriceItem' works by holding an empty variable 'HighestPriceItem' (set empty by making it
     * = null) and holding 'HighestPrice' = 0.0. Every time there is a price higher than the previous 'HighestPrice'
     * the new 'HighestPrice' replaces the old one. The 'item' associated with the current 'HighestPrice' is then returned.
     * @return
     */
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

    /**
     *
     * @param Year
     * @return
     * The method 'getAveragePriceofGivenYear' contains a formula to calculate the average price of items sold by an
     * auction house, given a year input by the user.
     */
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

    /**
     *
     * @param price
     * @return
     * The method 'getItemswithPriceGreaterThan' works by adding items with price higher than a price input by user
     * into a list and returning them.
     */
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