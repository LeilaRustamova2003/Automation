package sinifler.tapsiriq4;

public class Main {
    public static void main(String[] args) {
        int[] ededler = {10, 25, 5, 40, 15};

        System.out.println("MAx: " + MathUtils.max(ededler));
        System.out.println("Min: " + MathUtils.min(ededler));
        System.out.println("Average: " + MathUtils.average(ededler));
        System.out.println("Prime: " + MathUtils.isPrime(7));
    }
}