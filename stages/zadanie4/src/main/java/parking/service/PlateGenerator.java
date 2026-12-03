package parking.service;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

/**
 * Генерирует случайные номера разных форматов.
 * Номера не повторяются в пределах одного запуска.
 */
public class PlateGenerator {

    private static final String RU_LETTERS = "АВЕКМНОРСТУХ";
    private static final String EN_LETTERS = "ABCDEFGHJKLMNPRSTUVWXYZ";

    private final Random random = new Random();
    private final Set<String> usedPlates = new HashSet<>(); // уже выданные номера

    public String next() {
        String plate;
        do {
            plate = createPlate();
        } while (!usedPlates.add(plate)); // add вернёт false, если такой номер уже был
        return plate;
    }

    private String createPlate() {
        return switch (random.nextInt(3)) {
            case 0 -> ruLetter() + digits(3) + ruLetter() + ruLetter() + digits(2); // А123ВС77
            case 1 -> digits(1) + enLetters(3) + digits(3);                         // 1ABC234
            default -> enLetters(2) + "-" + digits(4);                              // AB-1234
        };
    }

    private String ruLetter() {
        return String.valueOf(RU_LETTERS.charAt(random.nextInt(RU_LETTERS.length())));
    }

    private String enLetters(int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(EN_LETTERS.charAt(random.nextInt(EN_LETTERS.length())));
        }
        return sb.toString();
    }

    private String digits(int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }
}
