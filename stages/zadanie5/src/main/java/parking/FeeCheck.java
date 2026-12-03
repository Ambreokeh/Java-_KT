package parking;

import parking.service.FeeCalculator;

import java.time.Duration;
import java.time.LocalDateTime;

/**
 * Проверочные расчёты из задания. Запускается отдельно (зелёный треугольник
 * рядом с main) и печатает таблицу "ожидалось / получилось".
 */
public class FeeCheck {

    public static void main(String[] args) {
        System.out.println("=== Таблица проверочных расчётов ===");
        check("20 минут ровно",        Duration.ofMinutes(20),                 0);
        check("20 минут и 1 секунда",  Duration.ofMinutes(20).plusSeconds(1),  200);
        check("1 час ровно",           Duration.ofHours(1),                    200);
        check("1 час и 1 секунда",     Duration.ofHours(1).plusSeconds(1),     400);
        check("12 часов ровно",        Duration.ofHours(12),                   2400);
        check("12 часов и 1 секунда",  Duration.ofHours(12).plusSeconds(1),    200);
        check("24 часа ровно",         Duration.ofHours(24),                   200);
        check("24 часа и 1 секунда",   Duration.ofHours(24).plusSeconds(1),    400);

        System.out.println();
        System.out.println("=== Примеры суточного тарифа ===");
        LocalDateTime in = LocalDateTime.of(2027, 12, 3, 10, 2);
        check("Пример 1 (23 ч 48 мин)", Duration.between(in, LocalDateTime.of(2027, 12, 4, 9, 50)), 200);
        check("Пример 2 (28 ч 1 мин)",  Duration.between(in, LocalDateTime.of(2027, 12, 4, 14, 3)), 400);
    }

    private static void check(String name, Duration stay, int expected) {
        int actual = FeeCalculator.calculate(stay);
        String result = (actual == expected) ? "OK" : "ОШИБКА";
        System.out.printf("%-26s ожидалось %5d ₽, получилось %5d ₽  [%s]%n", name, expected, actual, result);
    }
}
