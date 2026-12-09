public class Main {
    public static void main(String[] args) {
        Customer anna = new Customer(1, "Anna");
        Customer max = new Customer(2, "Max", "1234567890");
        RepairRequest first = new RepairRequest(101, "Laptop repair",
                anna, "Laptop", "No boot");
        SoftwareRequest second = new SoftwareRequest(102, "Install Java",
                anna, "Java", "25");
        NetworkRequest third = new NetworkRequest(103, "Check network",
                max, "192.0.2.10", "Lab 1");


        System.out.println(anna.describe(true));
        System.out.println("Phone updated: "
                + anna.setPhone("9876543210"));
        System.out.println("Phone updated: " + anna.setPhone("abc"));
        System.out.println(first.describe(true));
        System.out.println(second.describe(true));
        System.out.println(third.describe());

        System.out.println("Skip: " + first.changeStatus(Request.DONE));
        System.out.println("Start: "
                + first.changeStatus(Request.IN_PROGRESS));
        System.out.println("Finish: "
                + first.changeStatus(Request.DONE));
        System.out.println(first.describe());
        System.out.println(second.describe());
    }
}
