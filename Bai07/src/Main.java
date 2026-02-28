import java.util.Scanner;

public class Main {

    public static class PhanSo {
        int tu;
        int mau;

        PhanSo(int tu, int mau) {
            this.tu = tu;
            this.mau = mau;
        }

        boolean nhoHon(PhanSo ps) {
            return this.tu * ps.mau < ps.tu * this.mau;
        }

        boolean lonHon(PhanSo ps) {
            return this.tu * ps.mau > ps.tu * this.mau;
        }

        void xuat() {
            System.out.print(tu + "/" + mau);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap so luong phan so: ");
        int n = scanner.nextInt();
        while (n <= 0) {
            System.out.print("So luong phai > 0. Nhap lai: ");
            n = scanner.nextInt();
        }
        PhanSo[] ds = new PhanSo[n];

        for (int i = 0; i < n; i++) {
            int tu, mau;
            System.out.print("Nhap tu so phan so " + (i + 1) + ": ");
            tu = scanner.nextInt();
            do {
                System.out.print("Nhap mau so phan so " + (i + 1) + " (khac 0): ");
                mau = scanner.nextInt();
                if (mau == 0) {
                    System.out.println("Mau so khong duoc bang 0.");
                }
            } while (mau == 0);
            ds[i] = new PhanSo(tu, mau);
        }

        PhanSo min = ds[0];
        PhanSo max = ds[0];

        for (int i = 1; i < n; i++) {
            if (ds[i].nhoHon(min)) {
                min = ds[i];
            }
            if (ds[i].lonHon(max)) {
                max = ds[i];
            }
        }

        System.out.print("Phan so nho nhat: ");
        min.xuat();
        System.out.println();
        System.out.print("Phan so lon nhat: ");
        max.xuat();
        System.out.println();
        scanner.close();
    }
}

