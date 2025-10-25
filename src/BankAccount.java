import java.util.Locale;

class BankAccount {
    String surname;
    String name;
    String patronymic;
    double sum;

    BankAccount(String surname, String name, String patronymic, double sum) {
        this.surname = surname;
        this.name = name;
        this.patronymic = patronymic;
        this.sum = sum;
    }

    boolean ToDeposit(double quantity) {
        if (quantity > 0) {
            sum += quantity;
            System.out.println(name + ", вы внесли " + quantity + " рублей!");
            return true;
        } else {
            System.out.println("Сумма должна превышать 0 рублей!");
            return false;
        }
    }
    boolean ToWithdraw(double quantity) {
        if (quantity > 0 && quantity <= sum) {
            sum -= quantity;
            System.out.println(name + ", вы сняли " + quantity + " рублей!");
            return true;
        } else if (quantity > sum) {
            System.out.println("Недостаточно средств на счёте!");
            return false;
        } else {
            System.out.println("Сумма должна превышать 0 рублей!");
            return false;
        }
    }

    void ShowSum() {
        System.out.println("Ваш баланс составляет " + sum + " рублей!");
    }

    @Override
    public String toString() {
        return surname + " " + name + " " + patronymic;
    }

    String CSVLine() {
        return surname + ";" + name + ";" + patronymic + ";" +
                String.format(Locale.US, "%.2f", sum);
    }
}