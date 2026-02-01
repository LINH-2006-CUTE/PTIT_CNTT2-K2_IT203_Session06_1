package Bai3;

import java.util.Scanner;

public class MainBai3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Product p1 = new Product("LAP01", "Laptop Dell", 15000000);
        p1.hienThiSP();
        System.out.println(" giá âm ");
        p1.setGiaBan(-500000);
        p1.hienThiSP();
        System.out.println("giá dương ");
        p1.setGiaBan(14500000);
        p1.hienThiSP();
    }

    }
