package src;

public class ArrayCaseStudy {
    public static void main(String[] args) {

        int[] scores = {6, 8, 4, 9, 7, 5, 10, 3, 8, 2};

        int totalScore = 0;
        int maxScore = scores[0];
        int minScore = scores[0];
        int countPassed = 0;

        for (int i = 0; i < scores.length; i++) {
            int score = scores[i];
            totalScore += score; 

            if (score > maxScore) {
                maxScore = score; 
            }
            if (score < minScore) {
                minScore = score; 
            }
            if (score >= 7) {
                countPassed++; 
            }
        }

        double averageScore = (double) totalScore / scores.length; 

        System.out.println("=== ระบบวิเคราะห์คะแนนสอบก่อนเรียนของนักศึกษา ===");
        System.out.println("คะแนนรวมของนักศึกษาทั้งหมด: " + totalScore + " คะแนน");
        System.out.println("คะแนนเฉลี่ย: " + averageScore + " คะแนน");
        System.out.println("คะแนนสูงสุด: " + maxScore + " คะแนน");
        System.out.println("คะแนนต่ำสุด: " + minScore + " คะแนน");
        System.out.println("จำนวนนักศึกษาที่ได้คะแนนตั้งแต่ 7 คะแนนขึ้นไป: " + countPassed + " คน");

        System.out.print("นักศึกษาที่ควรได้รับการทบทวนเพิ่มเติม (คะแนน < 5): ");
        boolean hasReviewee = false;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] < 5) {

                System.out.print("นักศึกษาคนที่ " + (i + 1) + " (ได้ " + scores[i] + " คะแนน) ");
                hasReviewee = true;
            }
        }
        if (!hasReviewee) {
            System.out.print("ไม่มี");
        }
        System.out.println("\n------------------------------------------------");

    }
}
