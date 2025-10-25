//Задача 2. Банковский счёт
import java.util.Scanner;
import java.util.ArrayList;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        String filePath = "DataBase.txt";
        CheckAccount.checkFile(filePath);
        Transactions.checkTransactionsFile();

        Scanner sc = new Scanner(System.in);
        ArrayList<BankAccount> accounts = new ArrayList<>();

        System.out.println("Введите фамилию:");
        String surname = sc.next();
        System.out.println("Введите имя:");
        String name = sc.next();

        BankAccount current = CheckAccount.findSurnameAndName(filePath, surname, name);

        if (current != null) {
            System.out.println("Здравствуйте, " + current.name + " " + current.patronymic + "!");
        } else {
            System.out.println("Ваши данные не найдены.Необходимо зарегестрироваться.");
            System.out.println("Введите отчество:");
            String patronymic = sc.next();

            current = new BankAccount(surname, name, patronymic, 0.0);
            accounts.add(current);
            CheckAccount.updateAccount(filePath, current);
            System.out.println("Вы зарегестрированы!");
        }

        // Основное меню
        while (true) {
            System.out.println("\n------------------------------");
            System.out.println("Ваши данные: " + current);
            current.ShowSum();
            System.out.println("------------------------------");
            System.out.println("Выберите опцию:");
            System.out.println("1 — Пополнить баланс");
            System.out.println("2 — Снять средства");
            System.out.println("3 — Показать историю операций");
            System.out.println("4 — Выйти из программы");
            System.out.println("5 — Показать баланс");
            System.out.println("6 — Поиск по фамилии и имени");
            System.out.print("Ваш выбор: ");

            int option;
            try {
                option = sc.nextInt();
            } catch (Exception e) {
                AppExceptions.handleInputError();
                sc.next(); // очистка неверного ввода
                continue;
            }

            if (option == 1) {
                System.out.println("Введите сумму для пополнения:");
                double quantity = sc.nextDouble();
                if (current.ToDeposit(quantity)) {
                    CheckAccount.updateAccount(filePath, current);
                    Transactions.saveTransaction(current, "Пополнение", quantity);
                }
            } else if (option == 2) {
                System.out.println("Введите сумму для снятия:");
                double quantity = sc.nextDouble();
                if (current.ToWithdraw(quantity)) {
                    CheckAccount.updateAccount(filePath, current);
                    Transactions.saveTransaction(current, "Снятие", quantity);
                }
            } else if (option == 3) {
                Transactions.showTransactionsForClient(current);
            } else if (option == 4) {
                System.out.println("Спасибо, что пользуетесь нашим банком!");
                break;
            } else if (option == 5) {
                current.ShowSum();
            } else if (option == 6) {
                System.out.println("Введите фамилию для поиска:");
                String qs = sc.next();
                System.out.println("Введите имя для поиска:");
                String qn = sc.next();
                CheckAccount.searchBySurnameAndName(filePath, qs, qn);
            } else {
                System.out.println("Неизвестная опция! Попробуйте снова.");
            }
        }
    }
}

