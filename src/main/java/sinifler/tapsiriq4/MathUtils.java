package sinifler.tapsiriq4;
//Tapşırıq 4: MathUtils utility class-ı: max(int[]), min(int[]), average(int[]),
//isPrime(int) — hamısı static. Obyekt yaratmadan istifadə edin
public class MathUtils {
    public static int max(int[] ededler) {
        int max = ededler[0];

        for (int eded : ededler) {
            if (eded > max) {
                max = eded;
            }
        }
        return max;
    }

    public static int min(int[] ededler) {
        int min = ededler[0];

        for (int eded : ededler) {
            if (eded < min) {
                min = eded;
            }
        }
        return min;
    }

    public static double average(int[] ededler) {
        int cem = 0;

        for (int eded : ededler) {
            cem += eded;
        }
        return (double) cem / ededler.length;
    }

    public static boolean isPrime(int eded) {
        if (eded < 2) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(eded); i++) {
            if (eded % i == 0) {
                return false;
            }
        }
        return true;
    }
}
