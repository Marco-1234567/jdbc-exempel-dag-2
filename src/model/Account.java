package model;

public class Account {

    private int id;
    private int personId;
    private int balance;

    public Account(int personId, int balance) {
        this.personId = personId;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPersonId() {
        return personId;
    }

    public void setPersonId(int personId) {
        this.personId = personId;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "model.Account{" +
                "id=" + id +
                ", personId=" + personId +
                ", balance=" + balance +
                '}';
    }
}
