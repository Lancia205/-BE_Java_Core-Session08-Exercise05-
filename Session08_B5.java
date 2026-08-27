package Test;

public class Session08_B5 {
    public static void main(String[] args) {
        System.out.println("--- MỞ 3 TÀI KHOẢN NGÂN HÀNG MỚI ---");
        Account[] accounts = new Account[3];
        accounts[0] = new Account("Nguyễn Văn An", 5000000);
        accounts[1] = new Account("Trần Thị Hoa", 12000000);
        accounts[2] = new Account("Lê Văn Bình", 3500000);
        // Hiển thị danh sách tài khoản
        System.out.println("+-------------------------------------------------------+");
        System.out.println("|        DANH SÁCH TÀI KHOẢN MỞ MỚI (AUTO ID)          |");
        System.out.println("+-------------------------------------------------------|");
        for (Account account : accounts) {
            account.displayAccount();
        }
        System.out.println("+-------------------------------------------------------+");
    }
}
