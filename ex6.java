import java.io.IOException;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class InvalidAgeException extends Exception {
    public InvalidAgeException(String msg) {
        super(msg);
    }
}

class Logger {
    public static void logError(String message, Exception e) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String time = LocalDateTime.now().format(formatter);
        System.out.println(
                "[ERROR] " + time + " - " + message + " - " + e.getClass().getSimpleName() + ": " + e.getMessage());
    }
}

class User {
    private String name;
    private int age;
    public void setName(String name) {
        this.name = name;
    }
    public void setAge(int age) throws InvalidAgeException {
        if (age < 0) {
            throw new InvalidAgeException("Tuoi khong the am!");
        }
        this.age = age;
    }
    public void printUserInfo() {
        if (name != null) {
            System.out.println("Ten nguoi dung: " + name);
        } else {
            System.out.println("Ten nguoi dung chua duoc cap nhat");
        }
        System.out.println("Tuoi: " + age);
    }
}

class UserService {
    public static int parseAge(String input) {
        return Integer.parseInt(input);
    }
    public static int divideUsersIntoGroups(int totalUsers, int totalGroups) {
        return totalUsers / totalGroups;
    }
    public static void saveToFile(User user) throws IOException {
        throw new IOException("Khong the ghi du lieu xuong file");
    }
    public static void processUserData(User user) throws IOException {
        saveToFile(user);
    }
}

public class ex6 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        User user = new User();
        try {
            System.out.print("Nhap ten nguoi dung: ");
            String name = scanner.nextLine();
            user.setName(name);
            System.out.print("Nhap tuoi nguoi dung: ");
            String ageInput = scanner.nextLine();
            int age = UserService.parseAge(ageInput);
            user.setAge(age);
            user.printUserInfo();
            System.out.print("Nhap tong so nguoi dung: ");
            int totalUsers = Integer.parseInt(scanner.nextLine());
            System.out.print("Nhap so nhom muon chia: ");
            int totalGroups = Integer.parseInt(scanner.nextLine());
            int usersPerGroup = UserService.divideUsersIntoGroups(totalUsers, totalGroups);
            System.out.println("Moi nhom co: " + usersPerGroup + " nguoi");
            UserService.processUserData(user);
            System.out.println("Luu du lieu thanh cong");
        } catch (NumberFormatException e) {
            Logger.logError("Du lieu nhap vao khong phai so", e);
            System.out.println("Vui long nhap dung dinh dang so");
        } catch (ArithmeticException e) {
            Logger.logError("Loi chia nhom", e);
            System.out.println("Khong the chia cho 0!");
        } catch (InvalidAgeException e) {
            Logger.logError("Loi nghiep vu tuoi", e);
            System.out.println(e.getMessage());
        } catch (IOException e) {
            Logger.logError("Loi khi ghi file", e);
            System.out.println("Luu file that bai");

        } finally {
            scanner.close();
            System.out.println("Thuc hien don dep tai nguyen trong finally...");
        }
        System.out.println("Chuong trinh van tiep tuc chay...");
    }
}