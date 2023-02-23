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

}