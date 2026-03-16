import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        Scanner sc = new Scanner(System.in);

        boolean text = true;

        while(text) {
            System.out.print("""
                                            === БАНКІВСЬКА СИСТЕМА ===
                                            1. Створити новий рахунок
                                            2. Показати всі рахунки
                                            3. Поповнити рахунок
                                            4. Зняти кошти
                                            5. Переказати кошти
                                            0. Вийти                         
                    """);
        int choice = sc.nextInt();
        sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Введіть ПІБ клієнта: ");
                    String name = sc.nextLine();
                    System.out.print("Введіть вік: ");
                    int age = sc.nextInt();
                    System.out.print("Введіть номер рахунку: ");
                    int accNum = sc.nextInt();
                    System.out.print("Введіть початковий баланс: ");
                    double balance = sc.nextDouble();

                    bank.createAccount(name, age, accNum, balance);
                    break;

                case 2:
                    bank.printAllAccounts();
                    break;

                case 3:
                    System.out.print("Введіть номер рахунку для поповнення: ");
                    int depNum = sc.nextInt();
                    BankAccount depAccount = bank.getAccountByNumber(depNum);
                    if (depAccount != null) {
                        System.out.print("Введіть суму поповнення: ");
                        double depAmount = sc.nextDouble();
                        depAccount.deposit(depAmount);
                    }
                    break;

                case 4:
                    System.out.print("Введіть номер рахунку для зняття: ");
                    int withNum = sc.nextInt();
                    BankAccount withAccount = bank.getAccountByNumber(withNum);
                    if (withAccount != null) {
                        System.out.print("Введіть суму для зняття: ");
                        double withAmount = sc.nextDouble();
                        withAccount.withdraw(withAmount);
                    }
                    break;

                case 5:
                    System.out.print("Введіть номер рахунку ВІДПРАВНИКА: ");
                    int fromNum = sc.nextInt();
                    System.out.print("Введіть номер рахунку ОДЕРЖУВАЧА: ");
                    int toNum = sc.nextInt();
                    System.out.print("Введіть суму переказу: ");
                    double transferAmount = sc.nextDouble();

                    bank.transfer(fromNum, toNum, transferAmount);
                    break;
                case 0 :
                    text = false;
            };
        }
        }
    }