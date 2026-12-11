import java.util.Scanner;

public class Question1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1D Array for the months
        String[] months = {"JANUARY", "FEBRUARY", "MARCH", "APRIL", "MAY", "JUNE"};

        // 2D Array to store the customer data as required by the prompt [6 months][1 column]
        int[][] customerData2D = new int[6][1];

        System.out.println("--- Enter Customer Data ---");
        for (int i = 0; i < months.length; i++) {
            System.out.print("Enter number of customers for " + months[i] + ": ");
            customerData2D[i][0] = scanner.nextInt();
        }

        // Extract the 2D array into a 1D array to easily pass to our existing GardenService logic
        int[] customerData1D = new int[6];
        for (int i = 0; i < customerData2D.length; i++) {
            customerData1D[i] = customerData2D[i][0];
        }

        // Initialize services with user data
        GardenService service = new GardenService(months, customerData1D);
        PrintGardenService printer = new PrintGardenService(service, months, customerData1D);

        System.out.println("\n"); // Add some spacing before the report
        printer.printReport();

        scanner.close();
    }
}