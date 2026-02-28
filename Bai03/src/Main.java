import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;
        do {
            System.out.print("Nhap n (n > 0): ");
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

        for (int i = 0; i < n; i++) {
            System.out.print("Nhap phan tu thu " + (i + 1) + ": ");
            arr[i] = scanner.nextInt();
        }
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.println("Mang sau khi duoc sap xep tang dan:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        scanner.close();
    }
}
