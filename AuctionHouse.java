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
}
//Define a Java class AuctionHouse with appropriate fields, methods and constructor to store and retrieve
//the name of the auction house, and a list of items that it has sold. Include methods to return:
// The Item with the highest ever price sold at the auction house.
// The average item price recorded by the auction house in a given year.
// A list of all items sold by the auction house with a price greater than a given amount of money.
