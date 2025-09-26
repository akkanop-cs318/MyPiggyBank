package com.learning;

public class PiggyBank {
    String ownerName;
    double money;


    public PiggyBank(String ownerName, double money) {
        this.ownerName = ownerName;
        this.money = money;
    }

    public void addMoney(double amount) {
        this.money+=amount;
        System.out.println(this.ownerName + " ฝากเงินเป็นจำนวน " + amount + " บาท");
    }

    public void showMoney() {
        System.out.printf("กระปุกของ: %s มีเงินทั้งหมด %.2f บาท%n", this.ownerName, this.money);
    }

    public static void main(String[] args) {
        PiggyBank porjai = new PiggyBank("น้องพอใจ", 0.0);

        porjai.showMoney();

        porjai.addMoney(50.00);
        porjai.addMoney(200.00);
        porjai.addMoney(60.00);

        porjai.showMoney();
    }

}