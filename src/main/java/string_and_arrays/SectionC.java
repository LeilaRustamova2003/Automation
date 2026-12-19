package string_and_arrays;

import java.util.Scanner;

public class SectionC {
    public static void main(String[] args) {
        //• Tapşırıq 6: "€2.450,75" mətnindən double dəyər 2450.75 alın.
        String qiymet = "€2.450,75";

        String temiz = qiymet.replace("€", "")
                             .replace(".", "")
                             .replace(",", ".");
        double netice = Double.parseDouble(temiz);
        System.out.println(netice);
        System.out.println("\n");

        /*Tapşırıq 7: "Your code is: 839204. It expires in 5 min." mətnindən OTP
        kodunu çıxarıb int-ə çevirin*/
        String message = "Your code is: 839204. It expires in 5 min.";

//        String otp = message.replaceAll("[^0-9]", ""); // burda 5 min olani da isitfade edir duz deyil
        String otp = message.replaceAll(".*code is: (\\d+)\\..*", "$1");

        int otpCode = Integer.parseInt(otp);
        System.out.println(otpCode);

        //ve yaxud
        String otp2 = message.substring(14, 20); // 8 [14] index`dir ve sonuncu 4 ise[20] index de

        int otpCod = Integer.parseInt(otp2);
        System.out.println(otpCod);
        System.out.println("\n");

        // Tapşırıq 8: İstifadəçidən email alın, matches() ilə formatını yoxlayın və ternar
        //operatorla “Düzgün format” və ya “Yanlış format” çap edin
        Scanner scanner = new Scanner(System.in);

        System.out.print("Email daxil edin: ");
        String email = scanner.nextLine();

        String result = email.matches("[\\w.+-]+@[\\w-]+\\.[a-zA-Z]{2,}")
                ? "Duzgun format"
                : "Yanlis format";

        System.out.println(result);

        // if le
        if (email.matches("[\\w.+-]+@[\\w-]+\\.[a-zA-Z]{2,}")) {
            System.out.println("Duzgun format");
        } else {
            System.out.println("Yanlis format");
        }
        System.out.println("\n");


        //Tapşırıq 9: Verilən sözün palindrom olduğunu yoxlayın ("Level" → true), hərf fərqini
        //nəzərə almadan. İpucu: StringBuilder.reverse()
        String word = "Level";

        String lower = word.toLowerCase(); // butun herifleri kicik

        String reversed = new StringBuilder(lower).reverse().toString(); //StringBuilder obyekti yaradır, metini tersine cevirir, neticeni yeniden Stringe cevirir
        boolean resul = lower.equals(reversed); //lower = reversed ?
        System.out.println(resul);

        // ve ya biraz qisa
        boolean resul1 = word.equalsIgnoreCase(
                new StringBuilder(word).reverse().toString()
        ); // equalsingonercase boyuk kicik herf ferqini nezere almir

        System.out.println(resul1);
        System.out.println("\n");


        // Tapşırıq 10: İstifadəçidən məhsul adı alın və String.format() ilə XPath qurun:
        ////a[contains(text(),'%s')].
        System.out.println("Mehsul adini daxil edin: ");
        String mehsul = scanner.nextLine();

        String xpath = String.format("a[contains(text(),'%s')]", mehsul);
        System.out.println(xpath);
        System.out.println("\n");



        //• Tapşırıq 11: Cümlədə neçə 'a' hərfi olduğunu tapın. İpucu: cümlənin uzunluğunu
        //replace()-dən sonrakı uzunluqla müqayisə edin.
        String cumle = "Java is a programming language";

        int ilkinUzunluq = cumle.length();
        int yeniUzunluq = cumle.replace("a", "").length();
        int say = ilkinUzunluq - yeniUzunluq;
        System.out.println("a herfinin sayi: " + say);


    }
}
