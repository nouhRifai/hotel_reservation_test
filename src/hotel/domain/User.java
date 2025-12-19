package hotel.domain;

import java.time.Instant;

public class User {
    private final int userId;
    private int balance;
    private final Instant createdAt;
    private final Instant updatedAt;

    public User(int userId, int balance) {
        this.userId = userId;
        this.balance = balance;
        this.createdAt = Instant.now();
        this.updatedAt = Instant.now();
    }

    public int getUserId() {
        return userId;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return userId + "\t\t||\t" + balance;
    }
}
