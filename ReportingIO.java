import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class ReportingIO {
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
        int YearSold = scanner.nextInt():
        scanner.nextLine();

        System.out.println("Enter the item type: ");
        String ItemType = scanner.nextLine(); // Antique furniture, painting or sculpture.

        System.out.println("Enter the name of the auction house that sold the item: ");
        String AuctionHouseName = scanner.nextLine();

        AuctionHouse auctionHouse = findAuctionHousebyName(AuctionHouseName);
        if (auctionHouse == null) {
            System.out.printf("Auction House named %s was not found.", AuctionHouseName);
        }
        else {
            Item item = new Item(LotNumber, BuyerName, Price, YearSold, ItemType);
            auctionHouse.getAuctionHouseName(item);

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
                showHighestPriceItem(scanner);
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

        AuctionHouse auctionHouse = showAuctionHouseWithLargestAveragePrice
    }
}