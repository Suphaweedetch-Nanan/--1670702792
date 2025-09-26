package com.learning;

public class PiggyBank {

    // 1. กำหนด Fields: ประกาศตัวแปร 2 อย่างที่จำเป็นสำหรับกระปุกออมสิน
    String ownerName; // ชื่อเจ้าของกระปุก
    double money; // จำนวนเงินในกระปุก

    // 2. สร้าง Constructor:
    // Constructor ที่รับพารามิเตอร์ 1 ตัวคือ ownerName
    public PiggyBank(String ownerName) {
        // ให้กำหนดค่า ownerName ตามที่รับเข้ามา
        this.ownerName = ownerName;
        // กำหนดให้ money เริ่มต้นที่ 0.0 (เพราะกระปุกใหม่ยังไม่มีเงิน)
        this.money = 0.0;
    }

    // 3. สร้าง Methods: เขียนเมธอดง่ายๆ 2 ตัว
    // public void addMoney(double amount):
    public void addMoney(double amount) {
        // นำ amount ที่รับเข้ามา บวกเพิ่มเข้าไปใน money
        this.money += amount;
        // พิมพ์ข้อความง่ายๆ
        System.out.println("หยอดเงินใส่กระปุกของ [" + this.ownerName + "] จำนวน [" + amount + "] บาท");
    }

    // public void showMoney():
    public void showMoney() {
        // พิมพ์ข้อความสรุปว่า
        System.out.println("กระปุกของ [" + this.ownerName + "] มีเงินทั้งหมด [" + this.money + "] บาท");
    }
}