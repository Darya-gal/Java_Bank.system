import java.io.*;
import java.util.ArrayList;

class CheckAccount {
    static void checkFile(String filePath) {
        try {
            File file = new File(filePath);
            if (file.createNewFile()) {
                System.out.println("---------------------");
                System.out.println("|Банк готов к работе|");//База данных создана
                System.out.println("---------------------");
            } else {
                System.out.println("---------------------");
                System.out.println("|Банк готов к работе|");//База данных найдена
                System.out.println("---------------------");
            }
        } catch (IOException e) {
            System.out.println("Ошибка создания файла: " + e.getMessage());
        }
    }

    static BankAccount findSurnameAndName(String filePath, String inputSurname, String inputName) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            String inpSur = inputSurname.trim();
            String inpName = inputName.trim();
            while ((line = br.readLine()) != null) {
                if (line.isEmpty()) continue;
                String[] parts = line.split(";");
                if (parts.length < 4) continue;

                String sSur = parts[0].trim();
                String sName = parts[1].trim();
                String sPatr = parts[2].trim();
                double sSum;

                try {
                    sSum = Double.parseDouble(parts[3].trim().replace(",", "."));
                } catch (NumberFormatException ne) {
                    sSum = 0.0;
                }

                if (sSur.equalsIgnoreCase(inpSur) && sName.equalsIgnoreCase(inpName)) {
                    return new BankAccount(sSur, sName, sPatr, sSum);
                }
            }
        } catch (IOException e) {
            System.out.println("Ошибка чтения базы: " + e.getMessage());
        }
        return null;
    }

    static boolean updateAccount(String filePath, BankAccount acc) {
        ArrayList<String> lines = new ArrayList<>();
        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isEmpty()) continue;
                String[] parts = line.split(";");
                if (parts.length < 4) {
                    lines.add(line);
                    continue;
                }

                String sSur = parts[0].trim();
                String sName = parts[1].trim();
                String sPatr = parts[2].trim();

                if (sSur.equalsIgnoreCase(acc.surname)
                        && sName.equalsIgnoreCase(acc.name)
                        && sPatr.equalsIgnoreCase(acc.patronymic)) {
                    lines.add(acc.CSVLine());
                    found = true;
                } else {
                    lines.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Ошибка при чтении базы: " + e.getMessage());
            return false;
        }

        if (!found) {
            lines.add(acc.CSVLine());
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath, false))) {
            for (String row : lines) {
                bw.write(row);
                bw.newLine();
            }
            return true;
        } catch (IOException e) {
            System.out.println("Ошибка записи в файл: " + e.getMessage());
            return false;
        }
    }

    static void searchByAttributes(String filePath, String query) {
        String q = query.trim().toLowerCase();
        boolean any = false;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isEmpty()) continue;
                String[] p = line.split(";");
                if (p.length < 4) continue;

                String sSur = p[0].trim().toLowerCase(); // только фамилия
                if (sSur.contains(q)) {
                    any = true;
                    System.out.println(p[0] + " " + p[1] + " " + p[2] + " | баланс: " + p[3]);
                }
            }
        } catch (IOException e) {
            System.out.println("Ошибка поиска: " + e.getMessage());
        }

        if (!any) {
            System.out.println("(ничего не найдено)");
        }
    }

    static void searchBySurnameAndName(String filePath, String surnameQuery, String nameQuery) {
        String qs = surnameQuery.trim().toLowerCase();
        String qn = nameQuery.trim().toLowerCase();
        boolean any = false;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isEmpty()) continue;
                String[] p = line.split(";");
                if (p.length < 4) continue;

                String sSur = p[0].trim().toLowerCase();
                String sName = p[1].trim().toLowerCase();

                if (sSur.contains(qs) && sName.contains(qn)) {
                    any = true;
                    System.out.println(p[0] + " " + p[1] + " " + p[2] + " | баланс: " + p[3]);
                }
            }
        } catch (IOException e) {
            System.out.println("Ошибка поиска: " + e.getMessage());
        }

        if (!any) {
            System.out.println("(ничего не найдено)");
        }
    }
}