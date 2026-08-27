package Test;

public class Account {
    private static int autoId = 1001;
    private String accountNumber;
    private String customerName;
    private double balance;

    public Account(String customerName, double balance) {
        this.accountNumber = "ACC-" + autoId++;
        this.customerName = customerName;
        this.balance = balance;
    }

    public void displayAccount() {
        System.out.printf("| Mã TK: %-8s | Chủ TK: %-25s |%n", accountNumber, customerName);
        System.out.printf("| -> Số dư hiện tại: %,.0f VNĐ %-19s|%n", balance, "");
        System.out.println("|-------------------------------------------------------|");
    }
}
