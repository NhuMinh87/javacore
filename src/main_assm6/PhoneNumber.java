package main_assm6;

import java.util.ArrayList;

public class PhoneNumber {
    String name;
    ArrayList<String> phoneList;

    public PhoneNumber(String name, String phone) {
        this.name = name;
        this.phoneList = new ArrayList<>();
        this.phoneList.add(phone);
    }
}
