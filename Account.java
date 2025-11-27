package bank;

public class Account {
    String name;
    double amount;
    String type;

    public Account(String name, double amount, String type) {
        this.name = name;
        this.amount = amount;
        this.type = type;
    }

    @Override
    public int hashCode() {
        return (name + type).hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        Account a = (Account) obj;
        return this.name.equals(a.name) && this.type.equals(a.type);
    }

    public String toString() {
        return type + ": " + amount;
    }
}
