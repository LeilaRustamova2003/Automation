package string_and_arrays;

import java.util.Arrays;
import java.util.Scanner;

public class SectionB {
    public static void main(String[] args) {

        //• Tapşırıq 1: 4 məhsul qiymətindən ibarət double[] yaradın. Arrays.sort() ilə ən
        //ucuz və ən bahalı qiyməti, indekslərlə isə orta qiyməti tapın.
        double[] mehsullar = {155.0, 77.5, 47.0, 80.0};

        Arrays.sort(mehsullar);
        System.out.println("En ucuz: " + mehsullar[0]); // ilk de olan en ucuz
        System.out.println("En baha: " + mehsullar[mehsullar.length-1]); // sonda duran en baha

        double sum = mehsullar[0] + mehsullar[1] + mehsullar[2] + mehsullar[3];
        double avg = sum / mehsullar.length;
        System.out.printf("Cem: %.2f, Orta: %.2f%n", sum, avg);

        //bir basqa yol
        double orta = Arrays.stream(mehsullar).average().getAsDouble();
        System.out.println("Orta qiymet: " + orta);

        //ve ya
        double cem = 0;

        for (double qiymet : mehsullar) {
            cem += qiymet;
        }
        System.out.println("For ile orta qiymet: " + (double) cem / mehsullar.length);
        System.out.println("\n");

        // Tapşırıq 2: Massivin birinci və sonuncu elementlərinin yerini dəyişin (swap) və
        //nəticəni Arrays.toString() ilə çap edin

        double temp = mehsullar[0]; // tapisir birde ki siralanmis mehsullar

        mehsullar[0] = mehsullar[mehsullar.length - 1];
        mehsullar[mehsullar.length - 1] = temp;
        System.out.println("Swap: \n" +
                "{47.0, 77.5, 80.0, 155.0}: birinci və sonuncu elementlərinin yerini dəyişmek: \n"
                + Arrays.toString(mehsullar));
        System.out.println("\n");


        //• Tapşırıq 3: İstifadəçidən Scanner ilə 3 şəhər adı alıb String[] massivinə yazın,
        //sonra String.join() ilə vergüllə birləşdirib çap edin.
        Scanner input = new Scanner(System.in);

        String[] seherler = new String[3];

        System.out.print("Birinci seherin adini daxil et: ");
        seherler[0] = input.nextLine();

        System.out.print("Ikinci seheri daxil et: ");
        seherler[1] = input.nextLine();

        System.out.print("Ucuncu seheri daxil et: ");
        seherler[2] = input.nextLine();

        String netice = String.join(", ", seherler);
        System.out.println(netice);
        System.out.println("\n");


        //• Tapşırıq 4: İki int[] massivini Arrays.equals() ilə müqayisə edin: sıralamadan
        //əvvəl və Arrays.sort()-dan sonra.
        int[] num1 = {7, 2, 9, 1};
        int[] num2 = {1, 2, 7, 9};

        System.out.println("num1 evvel = " + Arrays.toString(num1));
        System.out.println("num2 evvel = " + Arrays.toString(num2));
        System.out.println("Siralamadan evvel: " + Arrays.equals(num1, num2));

        Arrays.sort(num1);
        Arrays.sort(num2);

        System.out.println("num1 sonra = " + Arrays.toString(num1));
        System.out.println("num2 sonra = " + Arrays.toString(num2));
        System.out.println("Siralamadan sonra: " + Arrays.equals(num1, num2));
        System.out.println("\n");



        //• Tapşırıq 5: 3 sətirlik login test məlumatı saxlayan String[][] yaradın. 2-ci test
        //halını printf ilə "email | password" formatında çap edin

        String[][] login = {

                //[0]                [1]
        /*[0]*/ {"test1@gmail.com", "12345"},
        /*[1]*/ {"test2@gmail.com", "abc123"},
        /*[2]*/ {"test3@gmail.com", "password"}

        };
        System.out.printf("Ikinci test halı: %n[1][0] | [1][1]: %s | %s%n",
                login[1][0],
                login[1][1]);
        System.out.println("Login test tamamlandi!");

    }
}
