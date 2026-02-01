package Bai5;

import java.util.Scanner;

public class MainBai5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Book myBook = new Book("Lập trình Java PTIT", "Pl & Lin", 95000);
        myBook.displayBookInfo();
    }
}