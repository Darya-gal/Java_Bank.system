import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class Transactions {
    static String transactionsFile = "Transactions.txt";

    static void checkTransactionsFile() {
        try {
            File f = new File(transactionsFile);
            if (f.createNewFile()) {
                System.out.println("Создана база транзакций!");
            }
        } catch (IOException e) {
            System.out.println("Ошибка при создании файла транзакций: " + e.getMessage());
        }
    }

    static void saveTransaction(BankAccount acc, String type, double amount) {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
        String time = now.format(fmt);

        String line = acc.surname + ";" + acc.name + ";" + acc.patronymic + ";" +
                type + ";" + amount + ";" + acc.sum + ";" + time;

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(transactionsFile, true))) {
            bw.write(line);
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Ошибка записи транзакции: " + e.getMessage());
        }
    }

    static void showTransactionsForClient(BankAccount acc) {
        System.out.println("\nИстория операций клиента " + acc.surname + ":");
        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader(transactionsFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isEmpty()) continue;
                String[] parts = line.split(";");
                if (parts.length < 7) continue;

                if (parts[0].equalsIgnoreCase(acc.surname)
                        && parts[1].equalsIgnoreCase(acc.name)
                        && parts[2].equalsIgnoreCase(acc.patronymic)) {
                    found = true;
                    System.out.println(parts[6] + " | " + parts[3] + " " + parts[4] + " руб. | Баланс: " + parts[5]);
                }
            }
        } catch (IOException e) {
            System.out.println("Ошибка чтения транзакций: " + e.getMessage());
        }

        if (!found) {
            System.out.println("(нет зарегистрированных операций)");
        }
    }
}