package main_assm6;

public class Main {
    public static void main(String[] args) {
        PhoneBook pb = new PhoneBook();

        pb.insertPhone("An", "0901");
        pb.insertPhone("An", "0902");
        pb.insertPhone("Binh", "0911");

        pb.searchPhone("An");

        pb.updatePhone("An", "0999");
        pb.searchPhone("An");

        pb.sort();
    }
}

