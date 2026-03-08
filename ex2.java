import java.util.Scanner;

public class ex2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap tong so nguoi: ");
        int tongNguoi = scanner.nextInt();
        System.out.print("Nhap so nhom muon chia: ");
        int soNhom = scanner.nextInt();
        try {
            int moiNhom = tongNguoi / soNhom;
            System.out.println("Moi nhom co: " + moiNhom + " nguoi");
        } catch (ArithmeticException e) {
            System.out.println("Khong the chia cho 0!");
        }
        System.out.println("Chuong trinh van tiep tuc chay...");
        scanner.close();
    }
}
