import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String str = "";
        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Nhập chuỗi");
            System.out.println("2. Đếm số ký tự");
            System.out.println("3. Đảo ngược chuỗi");
            System.out.println("4. Kiểm tra Palindrome");
            System.out.println("5. Chuẩn hóa chuỗi");
            System.out.println("6. Thoát");
            System.out.print("Nhập lựa chọn: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Nhập chuỗi: ");
                    str = scanner.nextLine();
                    break;

                case 2:
                    if (str.isEmpty()) {
                        System.out.println("Vui lòng nhập chuỗi trước!");
                        break;
                    }

                    int lower = 0;
                    int upper = 0;
                    int digit = 0;
                    int special = 0;

                    for (int i = 0; i < str.length(); i++) {
                        char c = str.charAt(i);

                        if (Character.isLowerCase(c)) {
                            lower++;
                        } else if (Character.isUpperCase(c)) {
                            upper++;
                        } else if (Character.isDigit(c)) {
                            digit++;
                        } else {
                            special++;
                        }
                    }

                    System.out.println("Chữ thường: " + lower);
                    System.out.println("Chữ hoa: " + upper);
                    System.out.println("Chữ số: " + digit);
                    System.out.println("Ký tự đặc biệt: " + special);
                    break;

                case 3:
                    if (str.isEmpty()) {
                        System.out.println("Vui lòng nhập chuỗi trước!");
                        break;
                    }

                    String reversed = new StringBuilder(str).reverse().toString();
                    System.out.println("Chuỗi đảo ngược: " + reversed);
                    break;

                case 4:
                    if (str.isEmpty()) {
                        System.out.println("Vui lòng nhập chuỗi trước!");
                        break;
                    }

                    String temp = str.replaceAll("\\s+", "").toLowerCase();

                    String reverse = new StringBuilder(temp).reverse().toString();

                    if (temp.equals(reverse)) {
                        System.out.println("Chuỗi là Palindrome");
                    } else {
                        System.out.println("Chuỗi không phải Palindrome");
                    }
                    break;

                case 5:
                    if (str.isEmpty()) {
                        System.out.println("Vui lòng nhập chuỗi trước!");
                        break;
                    }

                    str = str.trim().replaceAll("\\s+", " ");

                    if (!str.isEmpty()) {
                        str = Character.toUpperCase(str.charAt(0)) + str.substring(1);
                    }

                    System.out.println("Chuỗi sau khi chuẩn hóa: " + str);
                    break;

                case 6:
                    System.out.println("Kết thúc chương trình!");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 6);

        scanner.close();
    }
}