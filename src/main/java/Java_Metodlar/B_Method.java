package Java_Metodlar;

public class B_Method {

    //• Tapşırıq 1: max(int a, int b, int c) — üç ədədin ən böyüyünü qaytarsın.

    public static int max(int a, int b, int c) {
        if (a >= b && a >= c) {
            return a;
        } else if (b >= a && b >= c) {
            return b;
        } else {
            return c;
        }
    }


    //• Tapşırıq 2: isPrime(int n) — ədəd sadədirsə true qaytarsın. Sonra main-də 1-dən
    //50-yə qədər sadə ədədləri bu metodla çap edin.
    public static boolean isPrime(int n) {

        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
       return true;
    }



    // Tapşırıq 3: reverse(String s) — String-i tərsinə çevirib qaytarsın. Onu istifadə
    //edərək isPalindrome(String s) yazın.
    public static String reverse(String s) {
        String ters = "";

        for (int i = s.length() - 1; i >= 0; i--) {
            ters += s.charAt(i);
        }
        return ters;
    }
    public static boolean isPalindrome(String s) {
        return s.equals(reverse(s));
    }


    //• Tapşırıq 4: findMax(int[] arr), findMin(int[] arr), average(int[] arr)
    //metodlarını yazın.
    public static int findMax(int[] arr) {
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }
    public static int findMin(int[] arr) {
        int min = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return min;
    }
    public static double average(int[] arr) {
        int cem = 0;

        for (int i = 0; i < arr.length; i++) {
            cem += arr[i];
        }
        return (double) cem / arr.length;
    }




    //Tapşırıq 5: indexOf(String[] arr, String target) — elementin indeksini,
    //tapılmasa -1 qaytarsın.
    public static int indexOf(String[] arr, String target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equals(target)) {
                return i;
            }
        }
        return -1;
    }


    // Tapşırıq 6: area adlı overloaded metodlar: kvadrat (1 parametr), düzbucaqlı (2
    //parametr), dairə (double radius)
    public static double area(int teref) {
        double kvadratSahe = Math.pow(teref, 2);
        return kvadratSahe;
    }
    public static double area(double en, double uzun) {
        double duzbucaq = en * uzun;
        return duzbucaq;
    }
    public static double area(double radius) {
        double daire = Math.PI * Math.pow(radius, 2);
        return daire;
    }


    public static void main(String[] args) {
        System.out.println("--- Task1 ---");
        System.out.println("En boyuk eded: " + max(7, 9, 6));
        System.out.println("En boyuk eded: " + max(-17, -25, -12));
        System.out.println("En boyuk eded: " + max(40,12, 40));
        System.out.println("\n");


        System.out.println("--- Task2 ---");
        for (int i = 1; i <= 50; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println("\n");


        System.out.println("--- Task3 ---");

        String soz1 = "salam";
        String soz2 = "ana";
        String soz3 = "level";

        System.out.println(soz1 + " : " + reverse(soz1));
        System.out.println(soz1 + " : " + reverse(soz1)
                + " | Palindrome: " + isPalindrome(soz1));
        System.out.println(soz2 + " : " + reverse(soz2)
                + " | Palindrome: " + isPalindrome(soz2));
        System.out.println(soz3 + " : " + reverse(soz3)
                + " | Palindrome: " + isPalindrome(soz3));
        System.out.println("\n");

        System.out.println("--- Task4 ---");
        int[] ededler = {7, 20, 5, 2, 27};

        System.out.println("Massiv: " + java.util.Arrays.toString(ededler));
        System.out.println("En boyuk: " + findMax(ededler));
        System.out.println("En kicik: " + findMin(ededler));
        System.out.println("Ortalama: " + average(ededler));
        System.out.println("\n");


        System.out.println("--- Task5 ---");
        String[] diller = {"Java", "Python", "JavaScript", "C++"};
        System.out.println("Axtarılan dil: JavaScript");
        System.out.println("Index: " + indexOf(diller, "JavaScript"));
        System.out.println("\n");


        System.out.println("--- Task6 ---");
        System.out.println("Kvadratin sahesi : " + area(5));
        System.out.println("Duzbucaqlinin sahesi: " + area(4, 2));
        System.out.println("Daireini sahesi: " + area(4.2));
    }
}