package src;

import java.util.Stack;

public class StackCaseStudy {
    public static void main(String[] args) {
        Stack<String> undoStack = new Stack<>();

        undoStack.push("Type Data");
        undoStack.push("Type Structure");
        undoStack.push("Delete Structure");
        undoStack.push("Type Algorithm");
        undoStack.push("Type Java");

        System.out.println("=== ระบบ Undo ในโปรแกรมจดบันทึก ===");
        System.out.println("คำสั่งทั้งหมดใน Stack (จากล่างขึ้นบน): " + undoStack);

        System.out.println("\n--- เริ่มกระบวนการ Undo 2 ครั้ง ---");
        for (int i = 1; i <= 2; i++) {
            if (!undoStack.isEmpty()) {
                String poppedCommand = undoStack.pop();
                System.out.println("Undo ครั้งที่ " + i + ": ยกเลิกคำสั่ง -> \"" + poppedCommand + "\"");
            } else {
                System.out.println("ไม่สามารถ Undo ได้เนื่องจาก Stack ว่าง");
            }
        }

        System.out.println("\nสถานะของ Stack หลังจาก Undo ล่าสุด: " + undoStack);
        System.out.println("------------------------------------------------");

    }
}