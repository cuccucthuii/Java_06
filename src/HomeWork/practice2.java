package HomeWork;

import java.util.Scanner;
import java.util.regex.Pattern;

public class practice2 {

    private static final String EMAIL_REGEX = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,4}$";
    private static final String PHONE_REGEX = "^(0|\\+84|84)?(9|8|7|3|5)\\d{8}$";
    private static final String PASSWORD_REGEX =
            "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] currentUserInfo = new String[4];
        boolean isDataAvailable = false;

        do {
            System.out.println("\n********************* QUẢN LÝ NGƯỜI DÙNG *********************");
            System.out.println("1. Nhập thông tin người dùng");
            System.out.println("2. Chuẩn hóa họ tên");
            System.out.println("3. Kiểm tra email hợp lệ");
            System.out.println("4. Kiểm tra số điện thoại hợp lệ");
            System.out.println("5. Kiểm tra mật khẩu hợp lệ");
            System.out.println("6. Thoát");
            System.out.println("**************************************************************");
            System.out.print("Lựa chọn của bạn: ");

            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("\n 1. NHẬP THÔNG TIN NGƯỜI DÙNG");
                    isDataAvailable = true;

                    System.out.print("Nhập Họ và tên: ");
                    currentUserInfo[0] = sc.nextLine();

                        System.out.print("Nhập Email (theo quy định): ");
                        String email = sc.nextLine();
                        currentUserInfo[1] = email;

                        System.out.print("Nhập Số điện thoại: ");
                        String phone = sc.nextLine();
                        currentUserInfo[2] = phone;

                        System.out.print("Nhập Mật khẩu: ");
                        String password = sc.nextLine();
                        currentUserInfo[3] = password;

                    System.out.printf("Họ Tên: %s -- Email: %s -- SĐT: %s -- Mật khẩu: %s\n",
                            currentUserInfo[0], currentUserInfo[1], currentUserInfo[2], currentUserInfo[3]);
                    break;

                case 2:
                    System.out.println("\n 2. CHUẨN HÓA HỌ TÊN");
                    String oldName = currentUserInfo[0];
                    String name = oldName;

                    name = name.trim().replaceAll("\\s+", " ");

                    StringBuilder sb = new StringBuilder();
                    String[] words = name.split(" ");

                    for (String word : words) {
                        if (!word.isEmpty()) {
                            sb.append(Character.toUpperCase(word.charAt(0)))
                                    .append(word.substring(1).toLowerCase())
                                    .append(" ");
                        }
                    }
                    String newName = sb.toString().trim();
                    currentUserInfo[0] = newName;

                    System.out.println("Họ tên gốc: " + oldName);
                    System.out.println("Họ tên đã chuẩn hóa: " + currentUserInfo[0]);
                    break;

                case 3:
                    System.out.println("\n3. KIỂM TRA EMAIL HỢP LỆ");
                    String checkEmail = currentUserInfo[1];
                    System.out.println("Email cần kiểm tra: " + checkEmail);

                    if (Pattern.matches(EMAIL_REGEX, checkEmail)) {
                        System.out.println("mail Hợp lệ");
                    } else {
                        System.out.println("Không hộp lệ.");
                    }
                    break;

                case 4:
                    System.out.println("\n4. KIỂM TRA SỐ ĐIỆN THOẠI HỢP LỆ");
                    String checkPhone = currentUserInfo[2];
                    System.out.println("Số điện thoại cần kiểm tra: " + checkPhone);

                    if (Pattern.matches(PHONE_REGEX, checkPhone)) {
                        System.out.println("Hpự lệ");
                    } else {
                        System.out.println("Không hợp lệ");
                    }
                    break;

                case 5:
                    System.out.println("\n 5. KIỂM TRA MẬT KHẨU HỢP LỆ");
                    String checkPass = currentUserInfo[3];
                    System.out.println("Mật khẩu cần kiểm tra: " + checkPass);

                    if (Pattern.matches(PASSWORD_REGEX, checkPass)) {
                        System.out.println("Hợp lệ");
                    } else {
                        System.out.println("Không hợp lệ");
                    }
                    break;

                case 6:
                    System.exit(0);
                    break;

                default:
                    System.out.println("404");
            }
        } while (true);
    }
}
