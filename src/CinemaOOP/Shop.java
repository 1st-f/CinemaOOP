package src.CinemaOOP;

// เปลี่ยนจาก Interface เป็น Abstract Class เพื่อให้สามารถเก็บตัวแปรและเขียน Logic ส่วนกลางได้
public abstract class Shop {
    // ใช้ protected เพื่อให้คลาสลูก (Food, Snack, Drink) สามารถเข้าถึงตัวแปรเหล่านี้ได้โดยตรง
    protected String product;     // ชื่อสินค้า
    protected int credit;          // ราคาสินค้าต่อหน่วย

    // สร้าง Object กระเป๋าเงิน เพื่อใช้เชื่อมโยงการหักเงินและเติมเงิน
    protected Customerwallet customerwallet = new Customerwallet();

    public abstract void payment(int numPD, int many);
    /**
     * Method ส่วนกลางสำหรับคำนวณยอดเครดิตคงเหลือ (ไม่ต้องเขียนซ้ำในคลาสลูก)
     * @param currentcredit - ยอดเงินที่มีอยู่ในปัจจุบัน
     * @param sumtotal      - ยอดรวมราคาสินค้าที่ซื้อ
     */
    public void sumcredit(int currentcredit, int sumtotal) {
        int balancecredit = currentcredit - sumtotal; // คำนวณเงินทอนหรือเงินคงเหลือ

        // ตรวจสอบกรณีเงินไม่พอชำระ
        if (balancecredit < 0) {
            System.out.println("Your credit is not enough");
            System.out.println("Do you have credit : " + currentcredit + " bath");
            System.out.println("-------------------------------");
            // เรียกหน้าจอเติมเงินเพื่อให้ผู้ใช้ทำรายการต่อได้
            customerwallet.displayBalance();
        } else {
            // กรณีเงินพอชำระ: แสดงรายละเอียดการหักเงิน
            System.out.println("Current Credit : " + currentcredit + " - " + sumtotal + " = " + balancecredit + " Bath");
            System.out.println("-------------------------------");
            // อัปเดตยอดเงินคงเหลือใหม่กลับเข้าไปในกระเป๋าเงิน (Customerwallet)
            customerwallet.Topup(balancecredit);
        }
    }
}