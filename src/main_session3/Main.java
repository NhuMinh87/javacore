package main_session3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap canh a: ");
        double a = sc.nextDouble();

        System.out.print("Nhap canh b: ");
        double b = sc.nextDouble();

        System.out.print("Nhap canh c: ");
        double c = sc.nextDouble();

        TamGiac tg = new TamGiac(a, b, c);

        if (tg.isValidTriangle()) {
            System.out.println("Chu vi tam giac = " + tg.getPerimeter());
        } else {
            System.out.println("Khong phai tam giac hop le.");
        }

        sc.close();
    }
}
