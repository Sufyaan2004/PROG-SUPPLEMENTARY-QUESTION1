public class GardenService implements IGardenService {
    private String[] months;
    private int[] customerData;

    public GardenService(String[] months, int[] customerData) {
        this.months = months;
        this.customerData = customerData;
    }

    @Override
    public int GetTotalCustomers() {
        int total = 0;
        for (int num : customerData) {
            total += num;
        }
        return total;
    }

    @Override
    public double GetAverageCustomers() {
        if (customerData.length == 0) return 0;
        return (double) GetTotalCustomers() / customerData.length;
    }

    @Override
    public String GetMostCustomersByMonth() {
        int maxIndex = 0;
        for (int i = 1; i < customerData.length; i++) {
            if (customerData[i] > customerData[maxIndex]) {
                maxIndex = i;
            }
        }
        return months[maxIndex];
    }
}