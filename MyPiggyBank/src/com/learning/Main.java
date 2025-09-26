package com.learning;

/**
 * Class Main สำหรับทดสอบการทำงานของ PiggyBank
 * ตามขั้นตอนที่กำหนดในโจทย์
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== ยินดีต้อนรับสู่ระบบกระปุกออมสิน ===");
        System.out.println();

        // สร้างกระปุกใบแรก : สร้าง Object จาก Class PiggyBank โดยตั้งชื่อเจ้าของว่า "น้องพอใจ"
        PiggyBank nongPorjai = new PiggyBank("น้องพอใจ");

        // ดูเงินครั้งแรก : เรียกใช้เมธอด showMoney() ของ "น้องพอใจ" เพื่อดูว่าตอนแรกมีเงินเท่าไหร่ (ควรจะเป็น 0)
        System.out.println("📋 ตรวจสอบยอดเงินเริ่มต้น:");
        nongPorjai.showMoney();
        System.out.println();

        // หยอดเงิน : เรียกใช้เมธอด addMoney() 2-3 ครั้ง เพื่อหยอดเงินใส่กระปุก
        System.out.println("💰 เริ่มหยอดเงินใส่กระปุก:");
        nongPorjai.addMoney(20.0);
        nongPorjai.addMoney(50.0);
        nongPorjai.addMoney(10.50);
        System.out.println();

        // ดูเงินอีกครั้ง : เรียกใช้เมธอด showMoney() อีกครั้ง เพื่อดูยอดเงินล่าสุดหลังจากหยอดเงินไปแล้ว
        System.out.println("📊 ตรวจสอบยอดเงินหลังจากหยอดเงิน:");
        nongPorjai.showMoney();
        System.out.println();

        // ทดสอบเพิ่มเติม - สร้างกระปุกใบที่ 2
        System.out.println("=== ทดสอบสร้างกระปุกใบที่ 2 ===");
        PiggyBank nongSomchai = new PiggyBank("น้องสมชาย");

        nongSomchai.showMoney();
        nongSomchai.addMoney(100.0);
        nongSomchai.addMoney(25.75);
        nongSomchai.showMoney();
        System.out.println();

        System.out.println("=== สรุปยอดเงินทั้งหมด ===");
        nongPorjai.showMoney();
        nongSomchai.showMoney();

        System.out.println("\n🎉 การทดสอบเสร็จสิ้น!");
    }
}