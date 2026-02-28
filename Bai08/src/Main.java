import java.util.Scanner;

public class Main {
    public static void nhapMang(int[] a, int n, Scanner scanner) {
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap a[" + i + "] = ");
            a[i] = scanner.nextInt();
        }
    }

    public static void xuatMang(int[] a, int n) {
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }

    public static void demChanLe(int[] a, int n) {
        int chan = 0, le = 0;
        for (int i = 0; i < n; i++) {
            if (a[i] % 2 == 0) chan++;
            else le++;
        }
        System.out.println("So phan tu chan: " + chan + ", so phan tu le: " + le);
    }

    public static void tinhTrungBinh(int[] a, int n) {
        int tong = 0;
        for (int i = 0; i < n; i++) {
            tong += a[i];
        }
        System.out.println("Gia tri trung binh: " + (double) tong / n);
    }

    public static void timMaxMin(int[] a, int n) {
        int max = a[0];
        int min = a[0];
        for (int i = 1; i < n; i++) {
            if (a[i] > max)
                max = a[i];
            if (a[i] < min)
                min = a[i];
        }
        System.out.println("Phan tu lon nhat: " + max + ", phan tu nho nhat: " + min);
    }

    public static void xuatMangNguoc(int[] a, int n) {
        for (int i = n - 1; i >= 0; i--) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }

    public static void sapXepTangDan(int[] a, int n) {
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (a[i] > a[j]) {
                    int temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;
        do {
            System.out.print("Nhap so luong phan tu n (n > 0): ");
            while (!scanner.hasNextInt()) {
                System.out.println("Vui long nhap mot so nguyen!");
                scanner.next();
            }
            n = scanner.nextInt();
            if (n <= 0) {
                System.out.println("So luong phan tu phai lon hon 0. Vui long nhap lai!");
            }
        } while (n <= 0);
        int[] arr = new int[n];

        nhapMang(arr, n, scanner);
        System.out.print("Xuat mang vua nhap: ");
        xuatMang(arr, n);
        demChanLe(arr, n);
        tinhTrungBinh(arr, n);
        timMaxMin(arr, n);
        System.out.print("Xuat mang dao nguoc: ");
        xuatMangNguoc(arr, n);
        sapXepTangDan(arr, n);
        System.out.print("Xuat mang sau khi sap xep tang dan: ");
        xuatMang(arr, n);
        scanner.close();
    }
}