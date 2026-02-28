import java.util.Scanner;

public class Main {
    public static boolean laNamNhuan(int nam) {
        if ((nam % 4 == 0 && nam % 100 != 0) || nam % 400 == 0) return true;
        return false;
    }

    public static int soNgayTrongThang(int thang, int nam) {
        switch (thang) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                return 31;
            case 4: case 6: case 9: case 11:
                return 30;
            case 2:
                if (laNamNhuan(nam)) return 29;
                else return 28;
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap nam: ");
        int nam = scanner.nextInt();

        for (int thang = 1; thang <= 12; thang++) {
            System.out.println();
            System.out.println("+ Thang " + thang + ":");
            System.out.println("CN-T2-T3-T4-T5-T6-T7");
            int soNgay = soNgayTrongThang(thang, nam);
            for (int ngay = 1; ngay <= soNgay; ngay++) {
                System.out.printf("%2d ", ngay);
                if (ngay % 7 == 0) System.out.println();
            }
            System.out.println();
        }
        scanner.close();
    }
}

