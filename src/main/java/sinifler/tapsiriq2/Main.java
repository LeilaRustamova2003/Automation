package sinifler.tapsiriq2;

public class Main {
    public static void main(String[] args) {
        Student telebe1 = new Student("Leyla", "Rustemova", new int[] {80, 75, 90});
        Student telebe2 = new Student("Ayse", "Eliyeva", new  int[] {82, 85, 70});
        Student telebe3 = new Student("Alin", "Memmedova", new int[] {71, 92, 80});

        Student[] telebeler = {telebe1, telebe2, telebe3};

        Student enYuksek = telebeler[0];
        for (Student telebe : telebeler) {
            if (telebe.getAverage() > enYuksek.getAverage()) {
                enYuksek = telebe;
            }
        }
        System.out.println("En yukesek ortalamali telebe: ");
        enYuksek.printInfo();
    }
}
