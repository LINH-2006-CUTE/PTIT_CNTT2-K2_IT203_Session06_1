package Bai2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account myAcc = new Account("lin_ptit", "123456", "lin@example.com");
        myAcc.displayInfo();
        System.out.println("Đang thực hiện đổi mật khẩu...");
        myAcc.changePassword("123456", "new_password_2026");
        myAcc.displayInfo();
        myAcc.changePassword("wrong_pass", "abc");
    }

    }
