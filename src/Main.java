public class Main {
    public static void main(String[] args) {
        // Исходные данные
        int currentBalance = 563;    // текущий счёт клиента
        int refillAmount = 1500;   // сумма пополнения

        // Расчет бонусов
        int bonus = 0;
        if (refillAmount > 1000) {
            bonus = refillAmount / 100; // количество бонусных рублей при выполнении условия
        }

        // Итоговый баланс
        int finalBalance = currentBalance + refillAmount + bonus;

        // Вывод результата
        System.out.println("Бонусные рубли: " + bonus + " руб.");
        System.out.println("Итоговый счёт: " + finalBalance + " руб.");
    }
}

