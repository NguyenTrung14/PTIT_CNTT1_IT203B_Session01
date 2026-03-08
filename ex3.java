class User {
    private int age;
    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Tuoi khong the am!");
        }
        this.age = age;
    }
    public int getAge() {
        return age;
    }
}

public class ex3 {
    public static void main(String[] args) {
        User user = new User();
        try {
            user.setAge(-5);
            System.out.println("Tuoi: " + user.getAge());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Chuong trinh tiep tuc chay...");
    }
}