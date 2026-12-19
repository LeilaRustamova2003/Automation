package sertoperatorlari;

import java.util.Locale;
import java.util.Scanner;

public class PraktikaD {
    public static void main(String[] args) {
        // Tapşırıq 9:
        // İstifadəçidən HTTP status kodu alın. 200, 201, 204, 400, 401, 403, 404,
        //500 kodlarının hər biri üçün adını çap edin (məs. 401 → Unauthorized)

        Scanner scanner = new Scanner(System.in);

        System.out.print("HTTP status kodunu daxil edin: 200, 201, 204, 400, 401, 403, 404, 500\nHTTP: ");
        int httpKodu = scanner.nextInt();

        switch (httpKodu) {
            case 200 -> System.out.println("200- Ok");
            case 201 -> System.out.println("201- Created");
            case 204 -> System.out.println("204- No Content");
            case 400 -> System.out.println("400- Bad Request");
            case 401 -> System.out.println("401- Unauthorized");
            case 403 -> System.out.println("403- Forbidden");
            case 404 -> System.out.println("404- Not Found");
            case 500 -> System.out.println("500- Internal Server Error");
            default  -> System.out.println("Yanlış HTTP status kodu!");
        }
        System.out.println();


        // Tapşırıq 10: Mühit adı (dev / staging / prod) alın — böyük və ya kiçik hərflə yazıla
        //bilər. Base URL-i çap edin. prod seçildikdə əlavə xəbərdarlıq verin: “Diqqət:
        //production mühitində test!”.

        scanner.nextLine();
        System.out.print("Mühit adı daxil edin (dev / staging / prod): ");
        String muhit = scanner.nextLine().toLowerCase(Locale.ROOT);

        switch (muhit) {
            case "dev" -> System.out.println("Base URL: https://dev.example.com");
            case "staging" -> System.out.println("Base URL: https://staging.example.com");
            case "prod" -> {
                System.out.println("Base URL: https://example.com");
                System.out.println("Diqqət: production mühitində test!");
            }
            default -> System.out.println("Yanlış mühit adı!");
        }
        System.out.println();

        // Tapşırıq 11:
        // Qeydiyyat formasını yoxlayın: ad boş olmamalıdır, yaş 18-65 arasında
        //olmalıdır, şifrə ən azı 8 simvol olmalı və şifrə təkrarı ilə eyni olmalıdır. İlk tapılan xətanı
        //çap edin, xəta yoxdursa “Qeydiyyat uğurludur” yazın


        //ic-ice if

        System.out.print("Qeydiyyat ucun\nAdinizi daxil edin: ");
        String name = scanner.nextLine();

        if (name.isBlank()) {
            System.out.println("Ad bos ola bilmez!!");

        } else {
            System.out.print("Yasinizi daxil edin: ");
            int yas = scanner.nextInt();
            scanner.nextLine();

            if (yas < 18 || yas > 65) {
                System.out.println("Yaş 18-65 arasında olmalıdır!");

            } else {
                System.out.print("Sifreyi daxil edin (en az 8 semvol): ");
                String sifre = scanner.nextLine();

                if (sifre.length() < 8) {
                    System.out.println("Şifrə ən azı 8 simvol olmalıdır!");

                } else {
                    System.out.print("Şifrəni təkrar daxil edin: ");
                    String sifreTekrar = scanner.nextLine();

                    if (!sifre.equals(sifreTekrar)) {
                        System.out.println("Şifrələr eyni deyil!");

                    } else {
                        System.out.println("Qeydiyyat uğurludur!");
                    }
                }
            }
        }
        System.out.println();


        //• Tapşırıq 12:
        // API cavab müddətini (ms) və gözlənilən SLA-nı (ms) alın. Cavab SLA-dan
        //tezdirsə “PASSED”, SLA-dan 20%-ə qədər yavaşdırsa “WARNING”, daha yavaşdırsa
        //“FAILED” çap edin.


        System.out.print("API cavab muddetini daxil edin (ms): ");
        int cavabMuddeti = scanner.nextInt();

        System.out.print("Gozlenilen SLA-ni daxil edin (ms): ");
        int sla = scanner.nextInt();

        if (cavabMuddeti < sla) {
            System.out.println("PASSED");

        } else if (cavabMuddeti <= sla * 1.2) {
            System.out.println("WARNING");

        } else {
            System.out.println("FAILED");
        }

    }
}
