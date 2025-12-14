package HomeWork;

import java.util.Scanner;

public class practice1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int quantity;
        float[] point = new float[0];
        float dtb = 0;
        int count = 0;
        float sum = 0;
        float max = Float.MIN_VALUE;
        float min = Float.MAX_VALUE;
        int pass = 0;
        int fail = 0;
        int hight = 0;
        do {
            System.out.println("********************* MENU *********************");
            System.out.println("1. Nhập danh sách điểm sinh viên");
            System.out.println("2. In danh sách điểm");
            System.out.println("3. Tính điểm trung bình của các sinh viên");
            System.out.println("4. Tìm điểm sinh viên cao nhất và thấp nhất");
            System.out.println("5. Đếm số lượng sinh viên đạt và trượt");
            System.out.println("6. Sắp xếp điểm tăng dần");
            System.out.println("7. Thống kê số lượng sinh viên giỏi và xuất sắc");
            System.out.println("8. Thoát");
            System.out.println("************************************************");
            System.out.println("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("Nhập số lượng sinh viên: ");
                    quantity = Integer.parseInt(sc.nextLine());
                    point = new float[quantity];
                    for (int i = 0; i < quantity; i++) {
                        System.out.printf("Nhap diem sinh vien thu: %d:  ", (i + 1));
                        point[i] = Float.parseFloat(sc.nextLine());
                        count++;
                        sum += point[i];
                        if (max < point[i]) {
                            max = point[i];
                        }
                        if (min > point[i]) {
                            min = point[i];
                        }
                        if (point[i] < 5) {
                            fail++;
                        } else {
                            pass++;
                        }
                        if (point[i] >= 8) {
                            hight++;
                        }
                    }
                    break;
                case 2:
                    System.out.println("Danh sach diem sinh vien");
                    for (int i = 0; i < point.length; i++) {
                        System.out.println(point[i]);
                    }
                    break;
                case 3:
                    System.out.println("Điểm trung bình sinh viên");
                    dtb = sum / count;
                    System.out.println("Điểm trung bình: " + dtb);
                    break;
                case 4:
                    System.out.println("Điểm cao nhất: " + max);
                    System.out.println("Điểm thấp nhất: " + min);
                    break;
                case 5:
                    System.out.println("Tổng số sinh viên đạt và trượt");
                    System.out.println("Đạt: " + pass);
                    System.out.println("Trượt: " + fail);
                    break;
                case 6:
                    System.out.println("Sắp xếp điểm tăng dần");
                    for (int i = 0; i < point.length - 1; i++) {
                        for (int j = 0; j < point.length - i - 1; j++) {
                            if (point[j] > point[j + 1]) {
                                float temp = point[j];
                                point[j] = point[j + 1];
                                point[j + 1] = temp;
                            }
                        }
                    }
                    for (int i = 0; i < point.length; i++) {
                        System.out.println(point[i]);
                    }
                    break;
                case 7:
                    System.out.println("Số sinh viên có điểm cao: "+hight);
                    break;
                case 8:
                    System.exit(0);
                    break;
                default:
                    System.out.println("404");
            }
        } while (true);
    }
}
