import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class ReportingIO {
    public static void main(String[] args) {
        List<AuctionHouse> auctionHouses = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        do {
           System.out.println("~~~Menu~~~");
           System.out.println("1. Enter Auction House: ");
           System.out.println("2. Enter Item data: ");
           System.out.println("3. Auction house with largest average item price for a given year: ");
           System.out.println("4. Highest price item ever reported: ");
           System.out.println("5. Items sold with a price greater than a given amount: ");
           System.out.println("6. Exit");
           System.out.print("Enter your choice: ");
           choice = scanner.nextInt();
        }
    }
}
