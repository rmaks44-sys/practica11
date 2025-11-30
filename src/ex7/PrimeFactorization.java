import java.util.ArrayList;
import java.util.List;

// Главный класс программы
public class PrimeFactorization {

    // Точка входа в программу
    public static void main(String[] args) {
        // Тестирование на различных числах
        testFactorization(36);    // 2 2 3 3
        testFactorization(17);    // 17
        testFactorization(100);   // 2 2 5 5
        testFactorization(56);    // 2 2 2 7
        testFactorization(97);    // 97 (простое число)
    }

    // Метод для тестирования и вывода результатов
    private static void testFactorization(int n) {
        System.out.print(n + " = ");
        List<Integer> factors = factorize(n);
        for (int i = 0; i < factors.size(); i++) {
            if (i > 0) System.out.print(" * ");
            System.out.print(factors.get(i));
        }
        System.out.println();
    }

    // Основной публичный метод для разложения на множители
    public static List<Integer> factorize(int n) {
        List<Integer> factors = new ArrayList<>();
        if (n <= 1) {
            return factors; // Пустой список для n <= 1
        }
        // Запускаем рекурсивное разложение
        factorizeRecursive(n, 2, factors);
        return factors;
    }

    // Рекурсивный метод для разложения числа на простые множители
    private static void factorizeRecursive(int n, int divisor, List<Integer> factors) {
        // Базовый случай: если число стало 1, разложение завершено
        if (n == 1) {
            return;
        }

        // Если текущий делитель больше квадратного корня из n,
        // то оставшееся число n является простым
        if (divisor * divisor > n) {
            factors.add(n);
            return;
        }

        // Если n делится на divisor, добавляем divisor в множители
        // и продолжаем с тем же divisor (для учета кратности)
        if (n % divisor == 0) {
            factors.add(divisor);
            factorizeRecursive(n / divisor, divisor, factors);
        } else {
            // Если не делится, переходим к следующему делителю
            factorizeRecursive(n, divisor + 1, factors);
        }
    }
}