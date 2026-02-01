package Bai4;

import java.util.Scanner;

public class bai4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Employee nv1 = new Employee();
        Employee nv2 = new Employee("NV002", "Nguyen Van A");
        Employee nv3 = new Employee("NV003", "Le Thi B", 15000000);
        System.out.println("Danh sách nhân viên:");
        nv1.showw();
        nv2.showw();
        nv3.showw();
    }

    }
