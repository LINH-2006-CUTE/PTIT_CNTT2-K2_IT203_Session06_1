package BaiThucHanh;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount account1 = new BankAccount("VNA123", "Nguyễn Văn A", 1000000);
        BankAccount account2 = new BankAccount();
        account2.setAccountNumber("VNB456");
        account2.setAccountHolder("Trần Thị B");
        account2.setBalance(500000);

        System.out.println("Thông tin tài khoản ban đầu:");
        account1.showTotal();
        account2.showTotal();

        account1.setDepositTotal(500000);
        account2.withdrawTotal(200000);
        account2.withdrawTotal(1000000);

        System.out.println("\nThông tin tài khoản sau giao dịch:");
        account1.showTotal();
        account2.showTotal();
    }

    }
