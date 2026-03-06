package main_assm6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class PhoneBook extends Phone {

    ArrayList<PhoneNumber> PhoneList = new ArrayList<>();

    // 1. Thêm số điện thoại
    @Override
    public void insertPhone(String name, String phone) {
        for (PhoneNumber pn : PhoneList) {
            if (pn.name.equalsIgnoreCase(name)) {
                if (!pn.phoneList.contains(phone)) {
                    pn.phoneList.add(phone);
                }
                return;
            }
        }
        PhoneList.add(new PhoneNumber(name, phone));
    }

    // 2. Xóa người dùng
    @Override
    public void removePhone(String name) {
        PhoneList.removeIf(pn -> pn.name.equalsIgnoreCase(name));
    }

    // 3. Cập nhật số điện thoại (thay toàn bộ bằng số mới)
    @Override
    public void updatePhone(String name, String newphone) {
        for (PhoneNumber pn : PhoneList) {
            if (pn.name.equalsIgnoreCase(name)) {
                pn.phoneList.clear();
                pn.phoneList.add(newphone);
                return;
            }
        }
    }

    // 4. Tìm kiếm
    @Override
    public void searchPhone(String name) {
        for (PhoneNumber pn : PhoneList) {
            if (pn.name.equalsIgnoreCase(name)) {
                System.out.println("Ten: " + pn.name);
                System.out.println("So dien thoai: " + pn.phoneList);
                return;
            }
        }
        System.out.println("Khong tim thay!");
    }

    // 5. Sắp xếp theo tên
    @Override
    public void sort() {
        Collections.sort(PhoneList, Comparator.comparing(pn -> pn.name.toLowerCase()));
    }
}
