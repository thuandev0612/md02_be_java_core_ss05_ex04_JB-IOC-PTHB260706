package md02_ss05_bai4;

import java.util.Scanner;

public class PalindromeStringVerification {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(
                "--- CÔNG CỤ KIỂM TRA CHUỖI ĐỐI XỨNG PALINDROME ---"
        );

        System.out.print("Nhập chuỗi văn bản: ");
        String inputText = sc.nextLine();

        /*
         * Loại bỏ khoảng trắng, dấu câu và ký tự đặc biệt.
         * Sau đó chuyển toàn bộ thành chữ thường.
         */
        String cleanedText = inputText
                .replaceAll("[^a-zA-Z0-9]", "")
                .toLowerCase();

        // Đưa chuỗi đã làm sạch vào StringBuilder
        StringBuilder sb = new StringBuilder(cleanedText);

        // Đảo ngược và chuyển kết quả về String
        String reversedText = sb.reverse().toString();

        // So sánh nội dung hai chuỗi
        boolean isPalindrome =
                cleanedText.equals(reversedText);

        String conclusion;

        if (isPalindrome) {
            conclusion =
                    "LÀ CHUỖI ĐỐI XỨNG PALINDROME HOÀN HẢO";
        } else {
            conclusion =
                    "KHÔNG PHẢI CHUỖI ĐỐI XỨNG PALINDROME";
        }

        // In kết quả
        System.out.printf("""
                +-------------------------------------------------------+
                |           KẾT QUẢ PHÂN TÍCH CHUỖI ĐỐI XỨNG           |
                +-------------------------------------------------------+
                | Chuỗi gốc:          %s
                | Chuỗi làm sạch:     %s
                | Chuỗi đảo ngược:    %s
                |-------------------------------------------------------|
                | KẾT LUẬN:           %s
                +-------------------------------------------------------+
                """,
                inputText,
                cleanedText,
                reversedText,
                conclusion
        );
    }
}
