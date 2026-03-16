public class BankAccount {
    private String fullName;
    private int age;
    private int accountNumber;
    private double balance;

    public BankAccount(String fullName, int age ,int accountNumber, double balance){
        this.fullName = fullName;
        this.age = age;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount){
        if(amount > 0){
            balance += amount;
            System.out.print("Balance add"+amount);
        }else{
            System.out.println("value was > 0 ");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            System.out.println("Value -: " + balance);
        } else {
            System.out.println("Error");
        }
    }

    public void editOwnerInfo(String newFullName, int newAge) {
        this.fullName = newFullName;
        this.age = newAge;
        System.out.println("Інформацію про власника успішно оновлено.");
    }
}
