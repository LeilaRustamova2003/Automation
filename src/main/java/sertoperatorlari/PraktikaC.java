package sertoperatorlari;

import java.util.Scanner;

public class PraktikaC {
    public static void main(String[] args) {
        //• Tapşırıq 6:
        // Ay nömrəsi (1-12) alın və ayın adını Azərbaycan dilində çap edin.
        // Yanlış nömrə üçün “Belə ay yoxdur” yazın

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ayi reqem ile daxil edin\nDaxil et, (1-12): ");
        int ay = scanner.nextInt();

        //Modern switch statement ile
        switch (ay) {
            case 1 -> System.out.println("Yanvar");
            case 2 -> System.out.println("Fevral");
            case 3 -> System.out.println("Mart");
            case 4 -> System.out.println("Aprel");
            case 5 -> System.out.println("May");
            case 6 -> System.out.println("Iyun");
            case 7 -> System.out.println("Iyul");
            case 8 -> System.out.println("Avqust");
            case 9 -> System.out.println("Sentiyabr");
            case 10 -> System.out.println("Oktyabr");
            case 11 -> System.out.println("Noyabr");
            case 12 -> System.out.println("Dekabr");
            default -> System.out.println("Bele ay yoxdu!");
        }
        System.out.println();

        //break ile, classic switch

        switch (ay) {
            case 1:
                System.out.println("Yanvar");
                break;
            case 2:
                System.out.println("Fevral");
                break;
            case 3:
                System.out.println("Mart");
                break;
            case 4:
                System.out.println("Aprel");
                break;
            case 5:
                System.out.println("May");
                break;
            case 6:
                System.out.println("Iyun");
                break;
            case 7:
                System.out.println("Iyul");
                break;
            case 8:
                System.out.println("Avqust");
                break;
            case 9:
                System.out.println("Sentiyabr");
                break;
            case 10:
                System.out.println("Oktyabr");
                break;
            case 11:
                System.out.println("Noyabr");
                break;
            case 12:
                System.out.println("Dekabr");
                break;
            default:
                System.out.println("Bele ay yoxdu!");
                break;
        }



        //Tapşırıq 7: Kalkulyator: iki ədəd və operator (+ - * /) alın,
        // switch ilə nəticəni hesablayın. Sıfıra bölməni if ilə yoxlayın

        System.out.print("Ilk ededi daxil edin: ");
        int number1 = scanner.nextInt();

        System.out.print("Ikinci dedi daxil edin: ");
        int number2 = scanner.nextInt();

        System.out.print("Operator daxil edin!\n(+ - * /): ");
        char operator = scanner.next().charAt(0);

        switch (operator) {
            case '+' -> System.out.println("number1 + number2 = "
                    + number1 + " + " + number2 + " = "
                    + (number1 + number2));
            case '-' -> System.out.println("number1 - number2 = "
                    + number1 + " - " + number2 + " = "
                    + (number1 - number2));
            case '*' -> System.out.println("number1 * number2 = "
                    + number1 + " * " + number2 + " = "
                    + (number1 * number2));
            case '/' -> {
                if (number2 == 0) {
                    System.out.println("Sifira bolmek olmaz!! ");
                } else {
                    System.out.println("number1 / number2 = "
                            + number1 + " / " + number2 + " = "
                            + ((double) number1 / number2));
                }
            }
            default -> System.out.println("Duzgun operator daxil edin(+ - * /)!! ");
        }
        System.out.println();



        // Tapşırıq 8: Tapşırıq 6-nı müasir switch expression ilə yenidən yazın.


        String ayinAdi = switch (ay) {
            case 1 -> "Yanvar";
            case 2 -> "Fevral";
            case 3 -> "Mart";
            case 4 -> "Aprel";
            case 5 -> "May";
            case 6 -> "İyun";
            case 7 -> "İyul";
            case 8 -> "Avqust";
            case 9 -> "Sentyabr";
            case 10 -> "Oktyabr";
            case 11 -> "Noyabr";
            case 12 -> "Dekabr";
            default -> "Belə ay yoxdur";
        };
        System.out.println("(Switch expression ile) " + ayinAdi);


        scanner.close();
    }
}
