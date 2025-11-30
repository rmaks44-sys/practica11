import java.util.Scanner;

// Главный класс программы для проверки палиндромов
public class PalindromeChecker {

    // Точка входа в программу
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите слово: ");
        String word = scanner.nextLine().toLowerCase();

        // Проверяем, является ли слово палиндромом
        if (isPalindrome(word)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }

        scanner.close();

        // Дополнительные тесты
        System.out.println("\nДополнительные тесты:");
        testPalindrome("radar");     // YES
        testPalindrome("hello");     // NO
        testPalindrome("a");         // YES
        testPalindrome("");          // YES (пустая строка)
        testPalindrome("level");     // YES
    }

    // Метод для тестирования без ввода с клавиатуры
    private static void testPalindrome(String word) {
        System.out.print(word + " - ");
        if (isPalindrome(word)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }

    // Основной публичный метод для проверки палиндрома
    public static boolean isPalindrome(String word) {
        // Запускаем рекурсивную проверку с начала и конца строки
        return checkPalindrome(word, 0, word.length() - 1);
    }

    // Рекурсивный метод для проверки палиндрома
    private static boolean checkPalindrome(String word, int start, int end) {
        // Базовые случаи:

        // 1. Если начальный индекс больше или равен конечному,
        // значит мы проверили все символы (или остался один символ)
        if (start >= end) {
            return true;
        }

        // 2. Если символы на текущих позициях не совпадают,
        // слово не является палиндромом
        if (word.charAt(start) != word.charAt(end)) {
            return false;
        }

        // Рекурсивный шаг: проверяем следующую пару символов
        // Увеличиваем start и уменьшаем end
        return checkPalindrome(word, start + 1, end - 1);
    }
}