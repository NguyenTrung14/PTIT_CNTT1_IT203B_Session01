import java.util.Scanner;

public class ex1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Nhap tuoi cua ban: ");
            String input = scanner.nextLine();
            int age = Integer.parseInt(input);
            System.out.println("Tuoi cua ban la: " + age);
        } catch (NumberFormatException e) {
            System.out.println("Loi: Ban phai nhap so hop le, khong duoc nhap chu!");
        } finally {
            scanner.close();
            System.out.println("Thuc hien don dep tai nguyen trong finally...");
        }
    }
}
