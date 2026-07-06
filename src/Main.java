import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] diemSV = new double[0]; // Mảng ban đầu rỗng
        int choice;

        do {
            System.out.println("\n******************QUẢN LÝ ĐIỂM SV******************");
            System.out.println("1. Nhập danh sách điểm sinh viên");
            System.out.println("2. In danh sách điểm");
            System.out.println("3. Tính điểm trung bình của các sinh viên");
            System.out.println("4. Tìm điểm cao nhất và thấp nhất");
            System.out.println("5. Đếm số lượng sinh viên đạt và trượt");
            System.out.println("6. Sắp xếp điểm tăng dần");
            System.out.println("7. Thống kê số lượng sinh viên giỏi và xuất sắc");
            System.out.println("8. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Nhập số lượng sinh viên: ");
                    int n = scanner.nextInt();
                    diemSV = new double[n];
                    for (int i = 0; i < n; i++) {
                        while (true) {
                            System.out.print("Nhập điểm cho sinh viên thứ " + (i + 1) + " (0 - 10): ");
                            double diem = scanner.nextDouble();
                            if (diem >= 0 && diem <= 10) {
                                diemSV[i] = diem;
                                break;
                            } else {
                                System.out.println("Điểm không hợp lệ! Vui lòng nhập lại.");
                            }
                        }
                    }
                    System.out.println("Nhập danh sách điểm thành công!");
                    break;

                case 2:
                    if (diemSV.length == 0) {
                        System.out.println("Danh sách trống. Vui lòng nhập điểm trước!");
                    } else {
                        System.out.println("--- DANH SÁCH ĐIỂM SINH VIÊN ---");
                        for (int i = 0; i < diemSV.length; i++) {
                            System.out.printf("Sinh viên %d: %.2f\n", (i + 1), diemSV[i]);
                        }
                    }
                    break;

                case 3:
                    if (diemSV.length == 0) {
                        System.out.println("Danh sách trống!");
                    } else {
                        double tong = 0;
                        for (double diem : diemSV) {
                            tong += diem;
                        }
                        double dtb = tong / diemSV.length;
                        System.out.printf("Điểm trung bình của các sinh viên là: %.2f\n", dtb);
                    }
                    break;

                case 4:
                    if (diemSV.length == 0) {
                        System.out.println("Danh sách trống!");
                    } else {
                        double max = diemSV[0];
                        double min = diemSV[0];
                        for (double diem : diemSV) {
                            if (diem > max) max = diem;
                            if (diem < min) min = diem;
                        }
                        System.out.printf("Điểm cao nhất: %.2f\n", max);
                        System.out.printf("Điểm thấp nhất: %.2f\n", min);
                    }
                    break;

                case 5:
                    if (diemSV.length == 0) {
                        System.out.println("Danh sách trống!");
                    } else {
                        int dat = 0, truot = 0;
                        for (double diem : diemSV) {
                            if (diem >= 5) dat++;
                            else truot++;
                        }
                        System.out.println("Số lượng sinh viên đạt (>= 5): " + dat);
                        System.out.println("Số lượng sinh viên trượt (< 5): " + truot);
                    }
                    break;

                case 6:
                    if (diemSV.length == 0) {
                        System.out.println("Danh sách trống!");
                    } else {
                        // Thuật toán sắp xếp nổi bọt (Bubble Sort) để tăng dần
                        for (int i = 0; i < diemSV.length - 1; i++) {
                            for (int j = 0; j < diemSV.length - i - 1; j++) {
                                if (diemSV[j] > diemSV[j + 1]) {
                                    double temp = diemSV[j];
                                    diemSV[j] = diemSV[j + 1];
                                    diemSV[j + 1] = temp;
                                }
                            }
                        }
                        System.out.println("Đã sắp xếp điểm tăng dần. Hãy chọn chức năng 2 để xem kết quả.");
                    }
                    break;

                case 7:
                    if (diemSV.length == 0) {
                        System.out.println("Danh sách trống!");
                    } else {
                        int gioiXuatSac = 0;
                        for (double diem : diemSV) {
                            if (diem >= 8) {
                                gioiXuatSac++;
                            }
                        }
                        System.out.println("Số lượng sinh viên Giỏi và Xuất sắc (>= 8): " + gioiXuatSac);
                    }
                    break;

                case 8:
                    System.out.println("Cảm ơn bạn đã sử dụng chương trình! Tạm biệt.");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn lại từ 1 đến 8.");
            }
        } while (choice != 8);

        scanner.close();
    }
}