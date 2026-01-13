package domain;

public class Customer {

    private String name;
    private String email;

    public Customer(String name, String email) {
        if (name == null || name.isEmpty())
            throw new IllegalArgumentException("Name required");

        if (email == null || !email.contains("@"))
            throw new IllegalArgumentException("Invalid email");

        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }
}
