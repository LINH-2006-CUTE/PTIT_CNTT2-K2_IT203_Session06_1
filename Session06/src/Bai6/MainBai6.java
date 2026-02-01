package Bai6;

import java.util.Scanner;

public class MainBai6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        User u1 = new User(1, "lin_ptit", "secure123", "lin@ptit.edu.vn");
        User u2 = new User(2, "user_error", "pass123", "email_sai_dinh_dang");
        User u3 = new User(3, "anonymous", "", "test@gmail.com");
        u1.displayInfo();
        u2.displayInfo();
        u3.displayInfo();

    }
}