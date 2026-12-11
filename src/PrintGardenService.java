public class PrintGardenService {
    private GardenService service;
    private String[] months;
    private int[] customerData;

    // THIS is the constructor your Question1.java is looking for
    public PrintGardenService(GardenService service, String[] months, int[] customerData) {
        this.service = service;
        this.months = months;
        this.customerData = customerData;
    }

    public void printReport() {
        System.out.println("GARDEN SERVICE REPORT - 2026");
        System.out.println("*****************************");
        System.out.println("MONTHLY CUSTOMER DATA:");

        // Loop to display customers for every month
        for (int i = 0; i < months.length; i++) {
            System.out.printf("%-10s : %d\n", months[i], customerData[i]);
        }

        System.out.println("-----------------------------");
        System.out.println("TOTAL CUSTOMERS: " + service.GetTotalCustomers());
        System.out.println("AVERAGE CUSTOMERS: " + Math.round(service.GetAverageCustomers()));
        System.out.println("MOST CUSTOMERS BY MONTH: " + service.GetMostCustomersByMonth());
    }
}