class InvalidAgeException extends Exception {
    public InvalidAgeException(String msg) {
        super(msg);
    }
}

class User {
    private int age;
    public void setAge(int age) throws InvalidAgeException {
        if (age < 0) {
            throw new InvalidAgeException("Tuoi khong the am!");
        }
        this.age = age;
    }
    public int getAge() {
        return age;
    }
}

public class ex5 {
    public static void main(String[] args) {
        User user = new User();
        try {
            user.setAge(-10);
            System.out.println("Tuoi: " + user.getAge());
        } catch (InvalidAgeException e) {
            System.out.println("Loi: " + e.getMessage());
        }
        System.out.println("Chuong trinh van tiep tuc chay...");
    }
}


