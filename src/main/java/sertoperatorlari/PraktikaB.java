package sertoperatorlari;

import java.util.Scanner;

public class PraktikaB {
    public static void main(String[] args) {
        // Tapşırıq 1: İstifadəçidən ədəd alın və
        // onun müsbət, mənfi və ya sıfır olduğunu çap edin

        Scanner scanner = new Scanner(System.in);

        System.out.println("Bir eded daxil edin: ");
        int eded = scanner.nextInt();

        if (eded > 0) {
            System.out.println("Daxil edilen eded, musbet " + eded + "dir");

        } else if (eded < 0) {
            System.out.println("Daxil edilen eded, menfi " + eded + "dir");

        } else {
            System.out.println("Daxil edilen eded: " + eded + ", Sifirdir!");
        }
        System.out.println();


        // Tapşırıq 2:
        // Bal (0-100) alın və qiyməti çap edin:
        // A (91-100), B (81-90), C (71-80), D(61-70), E (51-60),
        // F (0-50). 0-dan kiçik və 100-dən böyük ballar üçün “Yanlış bal” yazın

        System.out.print("(0-100) arasi qiymet(bal) daxil edin!\n(0-100): ");
        int qiymet = scanner.nextInt();

        if (qiymet >= 91 && qiymet <= 100) {
            System.out.println("A");

        } else if (qiymet >= 81 && qiymet <= 90) {
            System.out.println("B");

        } else if (qiymet >= 71 && qiymet <= 80) {
            System.out.println("C");

        } else if (qiymet >= 61 && qiymet <= 70) {
            System.out.println("D");

        } else if (qiymet >= 51 && qiymet <= 60) {
            System.out.println("E");

        } else if (qiymet >= 0 && qiymet <= 50) {
            System.out.println("F");

        } else {
            System.out.println("Yanlis bal!");
        }
        System.out.println();


        // Tapşırıq 3: 3 ədəd alın və ən böyüyünü yalnız if-else ilə tapın.

        System.out.print("Uc eded daxil edin!\nBirinci eded: ");
        int number1 = scanner.nextInt();

        System.out.print("Ikinci ededi daxil et: ");
        int number2 = scanner.nextInt();

        System.out.print("Ucuncu ededi daxil edin: ");
        int number3 = scanner.nextInt();

        //max deyisenini if-else if ile
        int max;
        if (number1 >= number2 && number1 >= number3){
            max = number1;
            System.out.println("Birinci eded en boyukdur, " + max);

        } else if (number2 >= number1 && number2 >= number3) {
            max = number2;
            System.out.println("Ikinci eded en boyukdur, " + max);

        } else {
            max = number3;
            System.out.println("Ucuncu en boyukdur" + max);
        }


        //ikinci yol max olmadan

        if (number1 >= number2 && number1 >= number3) {
            System.out.println("Birinci eded en boyukdur: " + number1);

        } else if (number2 >= number1 && number2 >= number3) {
            System.out.println("Ikinci eded en boyukdur: " + number2);

        } else {
            System.out.println("Ucuncu eded en boyukdur: " + number3);
        }


        //ucuncu ise max la ferqli usul, evvelce birincini max teyin edib sonra diger ikisi ile buqayise edirik

        int max_ = number1;

        if (number2 > max_) {
            max_ = number2;
        }

        if (number3 > max_) {
            max_ = number3;
        }

        System.out.println("En boyuk eded: " + max_);

        System.out.println();



        //• Tapşırıq 4: İl daxil edin və onun uzun il olub-olmadığını yoxlayın.
        // Qayda: 4-ə bölünür və 100-ə bölünmür, və ya 400-ə bölünür.

        System.out.print("Il daxil edin: ");
        int il = scanner.nextInt();

        if (il % 4 == 0 && !(il % 100 == 0) || il % 400 == 0 ) { //il % 100 != 0 yazmaq olardi
            System.out.println("Uzun ildir!");
        } else {
            System.out.println("Uzun il deyil!");
        }
        System.out.println();




        // Tapşırıq 5: Yaş və bilet növünü ("VIP" / "standart") alın.
        // 18 yaşdan kiçiklər üçün bilet 50% endirimlidir,
        // VIP bilet 2 qat bahadır. Əsas qiymət: 20 AZN

        System.out.println("Yasinizi daxil edin: ");
        int yas = scanner.nextInt();
        scanner.nextLine();  //int den sonra String gelirse onun islemesi ucun

        System.out.println("Bilet novunu daxil edin (VIP yada standart)\n(Vip / standart): ");
        String biletNovu = scanner.nextLine();

        double biletQiymet = 20;
        if (yas < 18) {
            biletQiymet = biletQiymet * 0.5;
        }
        if (biletNovu.equalsIgnoreCase("VIP")) {
            biletQiymet = biletQiymet * 2;
        }
        System.out.println(biletQiymet);
        System.out.printf("%d yasli istifadeci %s biletini %.0f AZN qiymetine aldi.%n",
                yas, biletNovu, biletQiymet);
    }
}