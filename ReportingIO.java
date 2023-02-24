import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class ReportingIO {
    /**
     *
     * @param args
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Please choose an operation");
            System.out.println("1. Enter auction house data");
            System.out.println("2. Enter item data");
            System.out.println("3. Provide reporting statistics");
            System.out.println("4. Exit");

            int option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1:
                    enterAuctionHouseData(scanner);
                    break;
                case 2:
                    enterItemData(scanner);
                    break;
                case 3:
                    showReportingStatistics(scanner);
                    break;
                case 4:
                    System.out.println("Exiting the program");
                    return;
                default:
                    System.out.println("Operation chosen is invalid. Please enter a valid operation.");
            }
        }
    }
    private static List<AuctionHouse> AuctionHouses = new ArrayList<>();
    private static void enterAuctionHouseData(Scanner scanner) {
        System.out.println("Enter the name of the auction house: ");
        String AuctionHouseName = scanner.nextLine();

        AuctionHouse auctionHouse = new AuctionHouse(AuctionHouseName);
        AuctionHouses.add(auctionHouse);

        System.out.printf("Auction House %s has been added to the system.", AuctionHouseName);
    }
    private static void enterItemData(Scanner scanner) {
        System.out.print("Enter item lot number: ");
        long LotNumber = scanner.nextLong();
        scanner.nextLine();

        System.out.println("Enter name of buyer: ");
        String BuyerName = scanner.nextLine();

        System.out.println("Enter price of item: ");
        double Price = scanner.nextDouble();
        scanner.nextLine();

        System.out.println("Enter the year item was sold: ");
        int YearSold = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter the item type (Antique furniture, painting or sculpture): ");
        String ItemType = scanner.nextLine(); // Antique furniture, painting or sculpture.

        System.out.println("Enter the name of the auction house that sold the item: ");
        String AuctionHouseName = scanner.nextLine();

        AuctionHouse auctionHouse = getAuctionHouseByName(AuctionHouseName);
        if (auctionHouse == null) {
            System.out.printf("Auction House named %s was not found.", AuctionHouseName);
        }
        else {
            Item item = new Item(LotNumber, BuyerName, Price, YearSold, ItemType);
            auctionHouse.addItemsSold(item);

            System.out.printf("Item %d has been added to Auction House %s.", LotNumber, AuctionHouseName);
        }
    }
    private static void showReportingStatistics(Scanner scanner) {
        System.out.println("Please choose report desired.");
        System.out.println("1. Auction house with largest average item price for a given year");
        System.out.println("2. Highest price item ever reported (including all its details)");
        System.out.println("3. All items sold with a price greater than a given amount (including all their details)");

        int option = scanner.nextInt();
        scanner.nextLine();

        switch (option) {
            case 1:
                showAuctionHouseWithLargestAveragePrice(scanner);
                break;
            case 2:
                showLargestPriceItem(scanner);
                break;
            case 3:
                showItemsWithPriceGreaterThan(scanner);
                break;
            default:
                System.out.println("Operation chosen is invalid. Please enter a valid operation.");
        }
    }
    private static void showAuctionHouseWithLargestAveragePrice(Scanner scanner) {
        System.out.println("Please enter the year: ");
        int Year = scanner.nextInt();
        scanner.nextLine();

        Reporting reporting = new Reporting(AuctionHouses);
        AuctionHouse auctionHouseWithLargestAveragePrice = reporting.getAuctionHouseWithLargestAveragePrice(Year);

        if (auctionHouseWithLargestAveragePrice == null) {
            System.out.printf("No auction house found for year %d", Year);
        } else {
            System.out.printf("Auction house with largest average price in %d is %s.%n", Year,
                    auctionHouseWithLargestAveragePrice.getAuctionHouseName());
        }
    }
    private static void showLargestPriceItem(Scanner scanner) {
        Reporting reporting = new Reporting(AuctionHouses);
        Item largestPriceItem = reporting.getLargestPriceItem();

        if (largestPriceItem == null) {
            System.out.println("No items have been added to the system.");
        } else {
            System.out.printf("The largest price item ever reported is:\nLot Number: %d\nBuyer Name: %s" +
                            "\nPrice: $%.2f\nYear Sold: %d\nItem Type: %s",
                    largestPriceItem.getLotNumber(), largestPriceItem.getBuyerName(), largestPriceItem.getPrice(),
                    largestPriceItem.getYearSold(), largestPriceItem.getItemType());
        }
    }

    /**
     * The below codes are added to not only implement features required by the task, but to also call method
     * 'getItemsWithPriceGreaterThan' as a static method from the non static method in the 'Reporting' class.
     * @param scanner
     */
    private static void showItemsWithPriceGreaterThan(Scanner scanner) {
        System.out.println("Please enter the minimum price: ");
        double Price = scanner.nextDouble();
        scanner.nextLine();

        Reporting reporting = new Reporting(AuctionHouses);
        List<Item> itemsWithPriceGreaterThan = reporting.getItemsWithPriceGreaterThan(Price);

        if (itemsWithPriceGreaterThan.isEmpty()) {
            System.out.printf("No items found with price greater than %d", Price);
        } else {
            System.out.printf("Items with price greater than %.2f", Price);
            for (Item item : itemsWithPriceGreaterThan) {
                System.out.println(item);
            }
        }
    }

    private static AuctionHouse getAuctionHouseByName(String AuctionHouseName) {
        for (AuctionHouse auctionHouse : AuctionHouses) {
            if (auctionHouse.getAuctionHouseName().equals(AuctionHouseName)) {
                return auctionHouse;
            }
        }
        return null;
    }
}
