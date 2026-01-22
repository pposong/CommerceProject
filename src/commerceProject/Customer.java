package commerceProject;

public class Customer {

    private String name;
    private String email;
    private Grade grade;
    private int totalAmount;

    public Customer(String name, String email) {
        this.name = name;
        this.email = email;
        this.grade = Grade.BRONZE;
        this.totalAmount = 0;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Grade getGrade() {
        return grade;
    }

    public int getTotalAmount() {
        return totalAmount;
    }
}
