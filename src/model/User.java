package model;

public class User {
    private final String userId;
    private String name;
    private String upiId;

    public User(String userId, String name, String upiId) {
        this.userId = userId;
        this.name = name;
        this.upiId = upiId;
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUpiId() {
        return upiId;
    }

    public void setUpiId(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public String toString() {
        return name + " (" + userId + ")";
    }
}