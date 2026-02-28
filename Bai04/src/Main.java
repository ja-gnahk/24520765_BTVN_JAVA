import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int thang, nam;

        do {
            System.out.print("Nhap thang (1-12): ");
            thang = scanner.nextInt();
            if (thang < 1 || thang > 12) System.out.println("Thang khong hop le !!!");
        } while (thang < 1 || thang > 12);
        System.out.print("Nhap nam: ");
        nam = scanner.nextInt();

        int ngay;

        switch (thang) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                ngay = 31;
                break;
            case 4: case 6: case 9: case 11:
                ngay = 30;
                break;
            case 2:
                if ((nam % 400 == 0) || (nam % 4 == 0 && nam % 100 != 0)) {
                    ngay = 29;
                } else {
                    ngay = 28;
                }
                break;
            default:
                ngay = 0;
        }

        System.out.println("So ngay trong thang " + thang + "/" + nam + " la " + ngay + " ngay.");
        scanner.close();
    }
}