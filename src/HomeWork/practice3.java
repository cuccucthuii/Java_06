package HomeWork;

import java.util.Arrays;
import java.util.Scanner;
import java.util.regex.Pattern;

public class practice3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] danhSachBienSo = new String[0];

        do {
            System.out.println("\n*************** QUẢN LÝ BIỂN SỐ XE ***************");
            System.out.println("1. Thêm các biển số xe");
            System.out.println("2. Hiển thị danh sách biển số xe");
            System.out.println("3. Tìm kiếm biển số xe (Chính xác)");
            System.out.println("4. Tìm biển số xe theo mã tỉnh");
            System.out.println("5. Sắp xếp biển số xe tăng dần");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.println("\n--- 1. THÊM CÁC BIỂN SỐ XE ---");
                    System.out.print("Nhập số lượng biển số muốn THÊM: ");
                    int quantityToAdd = Integer.parseInt(sc.nextLine());

                    danhSachBienSo = new String[quantityToAdd];

                    for (int i = 0; i < danhSachBienSo.length ; i++) {
                        System.out.printf("Nhập biển số xe thứ %d: ", (i + 1));
                        danhSachBienSo[i] = sc.nextLine().trim().toUpperCase();
                    }
                    break;

                case 2:
                    System.out.println("\n--- 2. HIỂN THỊ DANH SÁCH BIỂN SỐ XE ---");
                    for (int i = 0; i < danhSachBienSo.length; i++) {
                        System.out.println(danhSachBienSo[i]);
                    }
                    break;

                case 3:
                    System.out.println("\n--- 3. TÌM KIẾM BIỂN SỐ XE ---");
                    System.out.print("Nhập biển số xe cần tìm: ");
                    String key = sc.nextLine().trim().toUpperCase();

                    boolean found = false;
                    for (String bienSo : danhSachBienSo) {
                        if (bienSo.equals(key)) {
                            found = true;
                            break;
                        }
                    }

                    if (found) {
                        System.out.println("Đã tìm thấy biển số: " + key);
                    } else {
                        System.out.println("Không tìm thấy biển số: " + key);
                    }
                    break;

                case 4:
                    System.out.println("\n--- 4. TÌM BIỂN SỐ XE THEO MÃ TỈNH ---");
                    String maTinh = sc.nextLine().trim();

                    if (maTinh.length() != 2 || !Pattern.matches("\\d{2}", maTinh)) {
                        System.err.println("Mã tỉnh không hợp lệ");
                        break;
                    }

                    System.out.println("\nKết quả: "+maTinh);
                    int countFound = 0;

                    for (String bienSo : danhSachBienSo) {
                        if (bienSo.length() >= 2) {
                            String bienSoMaTinh = bienSo.substring(0, 2);

                            if (bienSoMaTinh.equals(maTinh)) {
                                System.out.println("  -> " + bienSo);
                                countFound++;
                            }
                        }
                    }

                    if (countFound == 0) {
                        System.out.println("Không tìm thấy biển số nào thuộc tỉnh có mã " + maTinh + ".");
                    } else {
                        System.out.println("Tìm thấy tổng cộng: " + countFound);
                    }
                    break;

                case 5:
                    System.out.println("\n--- 5. SẮP XẾ1P BIỂN SỐ XE TĂNG DẦN ---");

                    for (int i = 0; i < danhSachBienSo.length - 1; i++) {
                        for (int j = 0; j < danhSachBienSo.length - 1 - i; j++) {
                            if (danhSachBienSo[j].compareTo(danhSachBienSo[j + 1]) > 0) {
                                String temp = danhSachBienSo[j];
                                danhSachBienSo[j] = danhSachBienSo[j + 1];
                                danhSachBienSo[j + 1] = temp;
                            }
                        }
                    }
                    for (int i = 0; i < danhSachBienSo.length; i++) {
                        System.out.println(danhSachBienSo[i]);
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
