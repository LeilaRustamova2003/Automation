package sinifler.tapsiriq2;
// Tapşırıq 2: Student — ad, soyad və int[] grades. Metodlar: getAverage(),
//getMaxGrade(), hasPassed() (orta ≥ 51). main-də 3 tələbədən massiv yaradıb ən yüksək ortalı tələbəni tapın
public class Student {
    private String ad;
    private String soyad;
    private int[] grades;

    public Student(String ad, String soyad, int[] grades) {
        this.ad = ad;
        this.soyad = soyad;
        this.grades = grades;
    }

    public double getAverage() {
        int cem = 0;

        for (int qiymet : grades) {
            cem += qiymet;
        }
        return (double) cem / grades.length;
    }


    public int getMaxGrade() {
        int max = grades[0];

        for (int qiymet : grades) {
            if (qiymet > max) {
                max = qiymet;
            }
        }
        return max;
    }


    public boolean hasPassed() {
        return getAverage() >= 51;
    }


    public void printInfo() {
        System.out.println("Ad: " + ad);
        System.out.println("Soyad: " + soyad);
        System.out.println("Qiymetlerin oralamasi: " + getAverage());
        System.out.println("En yukses qiymet: " + getMaxGrade());
        System.out.println("Ortalama 51 den yukeskdirmi(Kecibmi)? " + hasPassed());
    }
}
