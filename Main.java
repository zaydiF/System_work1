import java.util.Scanner;

public class Main {

    public static int maxChocolates(int money, int price, int wrap) {
        // Первоначальная покупка на имеющиеся деньги
        int chocolates = money / price;
        int wrappers = chocolates;

        // Пока есть достаточно обёрток для обмена
        while (wrappers >= wrap) {
            // Обмениваем обёртки на новые шоколадки
            int newChocolates = wrappers / wrap;
            chocolates += newChocolates;

            // Обновляем количество обёрток:
            // остатки от предыдущего обмена + обёртки от новых шоколадок
            wrappers = wrappers % wrap + newChocolates;
        }

        return chocolates;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Калькулятор максимального количества шоколадок ===");

        // Ввод имеющихся денег
        System.out.print("Введите количество денег ($): ");
        int money = scanner.nextInt();

        // Ввод цены за шоколадку
        System.out.print("Введите цену за одну шоколадку ($): ");
        int price = scanner.nextInt();

        // Ввод количества обёрток для обмена
        System.out.print("Введите количество обёрток для обмена на шоколадку: ");
        int wrap = scanner.nextInt();

        // Проверка на корректность введенных данных
        if (money <= 0 || price <= 0 || wrap <= 1) {
            System.out.println("Ошибка: все значения должны быть целыми числами больше 1!");
            return;
        }

        // Проверка, хватает ли денег хотя бы на одну шоколадку
        if (money < price) {
            System.out.println("Недостаточно денег для покупки даже одной шоколадки!");
            return;
        }

        // Расчет максимального количества шоколадок
        int result = maxChocolates(money, price, wrap);

        // Вывод результата
        System.out.println("\n=== Результат ===");
        System.out.println("Имеется денег: $" + money);
        System.out.println("Цена за шоколадку: $" + price);
        System.out.println("Обёрток для обмена: " + wrap);
        System.out.println("Максимальное количество шоколадок: " + result);

        // Дополнительная информация
        int initialPurchase = money / price;
        int extraFromWrappers = result - initialPurchase;
        System.out.println("Из них:");
        System.out.println("  - Куплено первоначально: " + initialPurchase);
        System.out.println("  - Получено по акции (за обёртки): " + extraFromWrappers);

        scanner.close();
    }
}