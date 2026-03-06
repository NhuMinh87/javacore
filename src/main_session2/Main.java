package main_session2;

public class Main {
    public static void  main (String[] args){
        //program
        // Car c = new Car(); // tao 1 object tu class Car
        Car c;
        c = new Car();
        int x = 10;
        c.brand = "Toyota";
        c.year = 2020;
        c.run();
        c.maintain();

        System.out.println("Hang xe:"+c.brand);
        boolean check = c.checkDate();
        if(check){
            System.out.println("xe dang con han su dung");
        }else{
            System.out.println("xe het han su dung");
        }
        Car b = new Car("BMW",2009);
        b.year = 2009;
        b.checkDate();

        Car d = new Car("A",2009);
    }
}
