import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double balance = 1000000; // Số dư ban đầu
        final double MIN_BALANCE = 50000; // Số dư tối thiểu cần duy trì

        System.out.println("=== MÔ PHỎNG RÚT TIỀN NGÂN HÀNG ===");
        System.out.printf("Số dư hiện tại: %,.0f VNĐ\n", balance);
        System.out.println("-----------------------------------");

        System.out.print("Nhập số tiền muốn rút: ");

        try {
            double withdrawAmount = Double.parseDouble(scanner.nextLine().trim());

            if (withdrawAmount <= 0) {
                System.out.println("Lỗi: Số tiền rút phải lớn hơn 0!");

            } else if (withdrawAmount > balance) {
                // Lỗi 1: Rút nhiều hơn số tiền đang có
                System.out.println("Lỗi: Số tiền rút vượt quá số dư!");

            } else if ((balance - withdrawAmount) < MIN_BALANCE) {
                // Lỗi 2: Rút xong thì số dư còn lại ít hơn mức tối thiểu cho phép
                System.out.println("Lỗi: Tài khoản phải duy trì số dư tối thiểu 50.000 đồng!");

            } else {
                // Rút tiền thành công
                balance -= withdrawAmount;
                System.out.println("\n✅ GIAO DỊCH THÀNH CÔNG!");
                System.out.printf("Số tiền đã rút: %,.0f VNĐ\n", withdrawAmount);
                System.out.printf("Số dư còn lại : %,.0f VNĐ\n", balance);
            }

        } catch (NumberFormatException e) {
            // Xử lý ngoại lệ khi nhập không phải là số hợp lệ
            System.out.println("Lỗi: Vui lòng nhập một số hợp lệ!");

        } finally {
            scanner.close();
            System.out.println("-----------------------------------");
            System.out.println("Cảm ơn bạn đã sử dụng dịch vụ!");
        }
    }
}