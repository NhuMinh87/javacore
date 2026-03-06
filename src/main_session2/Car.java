package main_session2;

public class Car {
    // attribute
    String brand; // class variable
    Integer year;
    // constructor - ham khoi tao
    public Car(){ // ham khoi tao khong tham so
        System.out.println("ABC XYZ...");
    }
    public Car(String brand, Integer year){ // ham khoi tao co tham so
        this.brand = brand;
        this.year = year;
    }
    // method - behavior
    public void run(){
        System.out.println(this.brand+" is running");
    }
    public void maintain(){
        System.out.println(this.brand+" is maintaining");
    }
    //ktra nam san xuat da qua han chua, gia dinh han 10 nam
    public boolean checkDate(){
        int now = 2026;
        int yearP = this.year; //doi tuong ngam dinh cua chinh no trong class
        if(now -yearP > 10){
            return false;
        }else{
            return true;
        }
    }
}
