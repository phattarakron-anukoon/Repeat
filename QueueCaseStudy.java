package src;

import java.util.LinkedList;
import java.util.Queue;

public class QueueCaseStudy {
    public static void main(String[] args) {

        Queue<String> patientQueue = new LinkedList<>();

        patientQueue.add("P001");
        patientQueue.add("P002");
        patientQueue.add("P003");
        patientQueue.add("P004");
        patientQueue.add("P005");
        System.out.println("=== ระบบคิวผู้ป่วยในคลินิกสุขภาพ ===");
        System.out.println("สถานะคิวผู้ป่วยเริ่มต้น: " + patientQueue);

        System.out.println("\n--- เรียกผู้ป่วยเข้ารับบริการ ---");
        for (int i = 1; i <= 2; i++) {
            if (!patientQueue.isEmpty()) {
                String servedPatient = patientQueue.remove();
                System.out.println("ผู้ป่วย " + servedPatient + " เข้ารับบริการเรียบร้อยแล้ว");
            } else {
                System.out.println("ไม่มีผู้ป่วยในคิว");
            }
        }

        patientQueue.add("P006");
        patientQueue.add("P007");
        System.out.println("\n(มีผู้ป่วย P006 และ P007 เข้ามาต่อคิวเพิ่ม)");

        if (!patientQueue.isEmpty()) {
            System.out.println("ผู้ป่วยคนถัดไปที่จะได้รับบริการคือ (peek): " + patientQueue.peek());
        }

        System.out.println("จำนวนผู้ป่วยที่ยังรออยู่ในคิวทั้งหมด (size): " + patientQueue.size() + " คน");

        System.out.println("สถานะคิวปัจจุบันคงเหลือ: " + patientQueue);
        System.out.println("------------------------------------------------");

    }
}