package main_session1;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Demo1 {
    public static void main(String[] args){
        //System.out.println("Hello World!");
        int x = 10;
        float y = 3.14f;
        double z = 3.14159;
        boolean t = true;
        char c = 'h';
        String s = "Hello World";

        System.out.println(s+x); // string + number -> string (giống JS)
        int u = 20;
        int v = 30;
        System.out.println(u+"+"+v+"="+add(u,v));
        System.out.println(u+"/"+v+"="+div(u,v));

        //nhap vao 1 so tu ban phim
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.println("n=");
        n = sc.nextInt();
        // kiem tra co phai so nguyen to hay ko
        // thong bao kqua
        if(isPrime(n)){
            System.out.println(n+"is prime!");
        }else{
            System.out.println(n+"is not a prime");
        }
       double p;
        p = sc.nextDouble();
    }

    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static int add(int a,int b){
        return a+b;
    }
    public static double div (int a,int b){
        if(b==0) return 0;
        return (double) a/b;
    }
}


