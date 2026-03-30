package Ex8_1;

public class Animals {
    private String name;
    private int age;

    // Constructor
    public Animals(String name, int age) {
        setName(name);
        setAge(age);
    }

    // Getter & Setter (Encapsulation)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Tên không hợp lệ!");
        } else {
            this.name = name;
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0) {
            System.out.println("Tuổi không hợp lệ!");
        } else {
            this.age = age;
        }
    }

    // Hiển thị thông tin
    public void displayInfo() {
        System.out.println("Tên: " + name);
        System.out.println("Tuổi: " + age);
    }

    // Âm thanh chung
    public String makeSound() {
        return "Some generic sound";
    }
}