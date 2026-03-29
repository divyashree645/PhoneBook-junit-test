import service.PhoneBookService;
import model.SearchResult;

import java.util.List;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {

        PhoneBookService service = new PhoneBookService();
        Scanner sc = new Scanner(System.in);

        try {

            System.out.print("Enter empId or name: ");
            String searchInput = sc.nextLine();

            System.out.print("Enter country (India/US): ");
            String country = sc.nextLine();

            // Calling service
            List<SearchResult> result = service.search(searchInput, country);

            // Check if result is empty
            if (result.isEmpty()) {
                System.out.println("No records found");
            } else {
                System.out.println("\n---- Employee Details ----");

                for (SearchResult emp : result) {
                    System.out.println("ID: " + emp.getEmpId());
                    System.out.println("Name: " + emp.getFirstName() + " " + emp.getLastName());
                    System.out.println("Phone: " + emp.getPhone());
                    System.out.println("Dept: " + emp.getDepartment());
                    System.out.println("----------------------");
                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }

}
