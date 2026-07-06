import java.util.Scanner;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Khởi tạo các biến lưu thông tin người dùng (Ban đầu để trống)
        String hoTen = "";
        String email = "";
        String soDienThoai = "";
        String matKhau = "";

        // Định nghĩa các biểu thức Regex mẫu
        // 1. Email: chữ_số@chữ_số.chữ_số (Ví dụ: abc@gmail.com)
        String emailRegex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$";

        // 2. Số điện thoại VN: Bắt đầu bằng 0, theo sau là 9 chữ số nữa (Tổng 10 số). Ví dụ các đầu số: 03, 05, 07, 08, 09
        String sdtRegex = "^0[35789]\\d{8}$";

        // 3. Mật khẩu: Ít nhất 8 ký tự, chứa ít nhất: 1 chữ hoa, 1 chữ thường, 1 chữ số, 1 ký tự đặc biệt
        String matKhauRegex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";

        int choice;

        do {
            System.out.println("\n***************** QUẢN LÝ NGƯỜI DÙNG *****************");
            System.out.println("1. Nhập thông tin người dùng");
            System.out.println("2. Chuẩn hóa họ tên");
            System.out.println("3. Kiểm tra email hợp lệ");
            System.out.println("4. Kiểm tra số điện thoại hợp lệ");
            System.out.println("5. Kiểm tra mật khẩu hợp lệ");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            choice = scanner.nextInt();
            scanner.nextLine(); // Đọc bỏ dòng trống sau khi nhập số

            switch (choice) {
                case 1:
                    System.out.print("Nhập họ và tên: ");
                    hoTen = scanner.nextLine();
                    System.out.print("Nhập email: ");
                    email = scanner.nextLine();
                    System.out.print("Nhập số điện thoại: ");
                    soDienThoai = scanner.nextLine();
                    System.out.print("Nhập mật khẩu: ");
                    matKhau = scanner.nextLine();
                    System.out.println("=> Đã lưu thông tin tạm thời!");
                    break;

                case 2:
                    if (hoTen.isEmpty()) {
                        System.out.println("Chưa có thông tin họ tên. Hãy nhập ở chức năng 1!");
                    } else {
                        // Tiến hành chuẩn hóa chuỗi
                        String trimmed = hoTen.trim(); // Xóa khoảng trắng thừa ở 2 đầu
                        String[] words = trimmed.split("\\s+"); // Tách các từ bởi 1 hoặc nhiều khoảng trắng
                        StringBuilder sb = new StringBuilder();

                        for (String word : words) {
                            if (!word.isEmpty()) {
                                // Viết hoa chữ cái đầu, viết thường các chữ cái sau
                                String head = word.substring(0, 1).toUpperCase();
                                String tail = word.substring(1).toLowerCase();
                                sb.append(head).append(tail).append(" ");
                            }
                        }
                        hoTen = sb.toString().trim(); // Cập nhật lại họ tên đã chuẩn hóa
                        System.out.println("Họ tên sau khi chuẩn hóa: " + hoTen);
                    }
                    break;

                case 3:
                    if (email.isEmpty()) {
                        System.out.println("Chưa nhập email!");
                    } else {
                        boolean isValidEmail = Pattern.matches(emailRegex, email);
                        if (isValidEmail) {
                            System.out.println("Email '" + email + "' HỢP LỆ.");
                        } else {
                            System.out.println("Email KHÔNG hợp lệ! Định dạng đúng ví dụ: example@domain.com");
                        }
                    }
                    break;

                case 4:
                    if (soDienThoai.isEmpty()) {
                        System.out.println("Chưa nhập số điện thoại!");
                    } else {
                        boolean isValidSdt = Pattern.matches(sdtRegex, soDienThoai);
                        if (isValidSdt) {
                            System.out.println("Số điện thoại '" + soDienThoai + "' HỢP LỆ.");
                        } else {
                            System.out.println("Số điện thoại KHÔNG hợp lệ! Phải gồm 10 chữ số và bắt đầu bằng đầu số di động VN (03, 05, 07, 08, 09...)");
                        }
                    }
                    break;

                case 5:
                    if (matKhau.isEmpty()) {
                        System.out.println("Chưa nhập mật khẩu!");
                    } else {
                        boolean isValidMk = Pattern.matches(matKhauRegex, matKhau);
                        if (isValidMk) {
                            System.out.println("Mật khẩu HỢP LỆ.");
                        } else {
                            System.out.println("Mật khẩu KHÔNG hợp lệ!");
                            System.out.println("- Phải có tối thiểu 8 ký tự.");
                            System.out.println("- Phải chứa ít nhất 1 chữ HOÁ, 1 chữ thường, 1 chữ số và 1 ký tự đặc biệt (@, $, !, %, *, ?, &).");
                        }
                    }
                    break;

                case 6:
                    System.out.println("Tạm biệt!");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn từ 1 đến 6.");
            }
        } while (choice != 6);

        scanner.close();
    }
}