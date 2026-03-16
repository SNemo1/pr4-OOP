import java.util.ArrayList;
import java.util.List;

public class Bank {

    private List<BankAccount> accounts;

    public Bank() {
        this.accounts = new ArrayList<>();
    }

    public void createAccount(String fullName, int age, int accountNumber, double balance) {
        BankAccount newAccount = new BankAccount(fullName, age, accountNumber, balance);
        accounts.add(newAccount);
        System.out.println("Рахунок #" + accountNumber + " успішно створено для " + fullName);
    }

    public BankAccount getAccountByNumber(int accountNumber) {
        for (BankAccount account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }
        System.out.println("Рахунок #" + accountNumber + " не знайдено.");
        return null;
    }

    public void printAllAccounts() {
        System.out.println("\n--- Список всіх рахунків у банку ---");
        for (BankAccount account : accounts) {
            System.out.println("Номер рахунку: " + account.getAccountNumber() +
                    " | ПІБ: " + account.getFullName() +
                    " | Баланс: " + account.getBalance());
        }
        System.out.println("------------------------------------\n");
    }

    public void transfer(int fromAccountNumber, int toAccountNumber, double amount) {
        BankAccount fromAccount = getAccountByNumber(fromAccountNumber);
        BankAccount toAccount = getAccountByNumber(toAccountNumber);

        if (fromAccount != null && toAccount != null) {
            if (fromAccount.getBalance() >= amount && amount > 0) {
                System.out.println("Ініціюємо переказ " + amount + " з рахунку #" + fromAccountNumber + " на #" + toAccountNumber);
                fromAccount.withdraw(amount);
                toAccount.deposit(amount);
                System.out.println("\nПереказ успішно завершено!");
            } else {
                System.out.println("Помилка: Недостатньо коштів для переказу або введено неправильну суму.");
            }
        } else {
            System.out.println("Помилка: Переказ неможливий, один з рахунків не існує.");
        }
    }
}
