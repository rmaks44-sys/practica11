// PrimeChecker.java
public class PrimeChecker {

    public static void main(String[] args) {
        // Тестирование
        System.out.println(isPrime(2));   // YES
        System.out.println(isPrime(17));  // YES
        System.out.println(isPrime(15));  // NO
        System.out.println(isPrime(1));   // NO (n>1 по условию)
    }

    public static String isPrime(int n) {
        // Базовый случай: числа меньше 2 не являются простыми
        if (n <= 1) {
            return "NO";
        }
        // Запускаем рекурсивную проверку с делителем 2
        return checkPrime(n, 2) ? "YES" : "NO";
    }

    private static boolean checkPrime(int n, int divisor) {
        // Базовый случай: если делитель превысил квадратный корень из n,
        // значит число простое
        if (divisor * divisor > n) {
            return true;
        }

        // Если n делится на divisor без остатка, значит число составное
        if (n % divisor == 0) {
            return false;
        }

        // Рекурсивный вызов с увеличением делителя
        return checkPrime(n, divisor + 1);
    }
}