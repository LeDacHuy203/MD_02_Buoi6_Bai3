import java.util.Scanner;

public class bai3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] licensePlate = new String[10000];
        int currentIndex = 0;
        String regexPlate =
                "^(29|30|51|52|16)[A-Z]-\\d{3}\\.\\d{2}$";
        do {
            System.out.println("********************* QUẢN LÝ BIỂN SỐ XE *******************************");
            System.out.println("1. Thêm các biển số xe");
            System.out.println("2. Hiển thị danh sách biển số xe");
            System.out.println("3. Tìm kiếm biển số xe");
            System.out.println("4. Tìm biển số xe theo mã tỉnh");
            System.out.println("5. Sắp xếp biển số xe tăng dần");
            System.out.println("6. Thoát");
            System.out.print("Lực chọn của bạn: ");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    System.out.print("Nhập số lượng biển số: ");
                    int n = Integer.parseInt(scanner.nextLine());
                    for (int i = 0; i < n; i++) {
                        String plate;
                        do {
                            System.out.println("Nhập biển số thứ " + (currentIndex + 1) + ": ");
                            plate = scanner.nextLine().trim();
                            if (!plate.matches(regexPlate)) {
                                System.out.println("Biển số không hợp lệ.");
                            }
                        } while (!plate.matches(regexPlate));
                        licensePlate[currentIndex] = plate;
                        currentIndex++;
                    }
                    break;
                case 2:
                    if (currentIndex == 0) {
                        System.out.println("Danh sách rỗng.");
                    } else {

                        for (int i = 0; i < currentIndex; i++) {
                            System.out.println(licensePlate[i]);
                        }

                    }
                    break;
                case 3:
                    if (currentIndex == 0) {
                        System.out.println("Danh sách rỗng.");
                        break;
                    }
                    System.out.print("Nhập biển số cần tìm: ");
                    String search = scanner.nextLine();

                    boolean found = false;
                    for (int i = 0; i < currentIndex; i++) {
                        if (licensePlate[i].equalsIgnoreCase(search)) {
                            System.out.println("Đã tìm thấy: " + licensePlate[i]);
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Không tìm thấy");
                    }
                    break;
                case 4:
                    if (currentIndex == 0) {
                        System.out.println("Danh sách rỗng.");
                        break;
                    }
                    System.out.print("Nhập mã tỉnh cần tìm: ");
                    String province = scanner.nextLine();

                    boolean foundProvince = false;
                    for (int i = 0; i < currentIndex; i++) {
                        if (licensePlate[i].startsWith(province)) {
                            System.out.println("Đã tìm thấy: " + licensePlate[i]);
                            foundProvince = true;

                        }
                    }
                    if (!foundProvince) {
                        System.out.println("Không tìm thấy");
                    }
                    break;
                case 5:
                    for (int i = 0; i < currentIndex - 1; i++) {
                        int minIndex = i;
                        for (int j = i + 1; j < currentIndex; j++) {
                            if (licensePlate[minIndex].compareTo(licensePlate[j]) > 0) {
                                minIndex = j;
                            }
                        }
                        String temp = licensePlate[i];
                        licensePlate[i] = licensePlate[minIndex];
                        licensePlate[minIndex] = temp;
                    }
                    System.out.println("Đã sắp xếp.");
                    for (int i = 0; i < currentIndex; i++) {
                        System.out.println(licensePlate[i]);
                    }
                    break;
                case 6:
                    System.out.println("Đã thoát!!!");
                    System.exit(0);

                default:

                    System.out.println("Nhập sai!!");


            }
        } while (true);

    }
}
