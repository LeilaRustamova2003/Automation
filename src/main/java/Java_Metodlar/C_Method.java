package Java_Metodlar;

public class C_Method {
    //• Tapşırıq 7: isStrongPassword(String pwd) — ən azı 8 simvol, ən azı bir rəqəm, bir
    //böyük və bir kiçik hərf. Hər yoxlamanı ayrıca köməkçi metodla yazın (hasUpperCase,
    //hasDigit...)
    public static boolean isStrongPassword(String pwd){
        if (pwd.length() >= 8 && hasLowerCase(pwd) && hasUpperCase(pwd) && hasDigit(pwd)) {
            return true;
        }
        return false;

    }
    public static boolean hasUpperCase(String pwd) {
        for (int i = 0; i < pwd.length(); i++) {

            char herf = pwd.charAt(i);
            if (Character.isUpperCase(herf)) {
                return true;
            }
        }
        return false;
    }
    public static boolean hasLowerCase(String pwd) {
        for (int i = 0; i < pwd.length(); i++) {

            char herf = pwd.charAt(i);
            if (Character.isLowerCase(herf)) {
                return true;
            }
        }
        return false;
    }
    public static boolean hasDigit(String pwd) {
        for (int i = 0; i < pwd.length(); i++) {

            char herf = pwd.charAt(i);
            if (Character.isDigit(herf)) {
                return true;
            }
        }
        return false;
    }



    //• Tapşırıq 8: extractNumber(String text) — "Showing 1-10 of 250 results" kimi
    //mətndən son ədədi qaytarsın.
    public static int extractNumber(String text) {
        String reqemler = "";
        int sonReqem = 0;

        for (int i = 0; i < text.length(); i++) {
            char herf = text.charAt(i);

            if (Character.isDigit(herf)) {
                reqemler += herf;
            } else {
                if (!reqemler.isEmpty()) {
                    sonReqem = Integer.parseInt(reqemler);
                    reqemler = "";
                }
            }
        }
        if (!reqemler.isEmpty()) {
            sonReqem = Integer.parseInt(reqemler);
        }
        return sonReqem;
    }



    // Tapşırıq 9: assertTrue(boolean condition, String testName) və
    //assertContains(String actual, String expectedPart, String testName)
    //metodlarını Ssenari 2-dəki üslubda yazın.

    public static void assertTrue(boolean condition, String testName) {
        if (condition) {
            System.out.println("PASS: " + testName);
        } else {
            System.out.println("FAIL: " + testName);
        }
    }
    public static void assertContains(String actual, String expectedPart, String testName) {
        if (actual.contains(expectedPart)) {
            System.out.println("PASS: " + testName);
        } else {
            System.out.println("FAIL: " + testName);
        }
    }




    /// Tapşırıq 10 (flaky test analizi): Testlər 10 dəfə işlədilib, nəticələr üç massivdə
    /// verilib: String[] tests = {"loginTest", "searchTest", "checkoutTest",
    /// "profileTest"}, int[] totalRuns = {10, 10, 10, 10}, int[] failedRuns = {0,
    /// 3, 10, 1}. Aşağıdakı metodları yazın: calcFailRate(int failed, int total) —
    /// uğursuzluq faizini qaytarsın; getStatus(double failRate) — 0% olduqda "STABLE",
    /// 100% olduqda "BROKEN", digər hallarda "FLAKY" qaytarsın; printTable(...) — hər
    /// test üçün ad, faiz və statusu printf ilə cədvəl şəklində çap etsin;
    /// isReleaseBlocked(...) — ən azı bir test "BROKEN" olarsa true qaytarsın. main-də
    /// bu metodları çağırıb nəticədə "RELEASE OK" və ya "RELEASE BLOCKED" çap edin

    static String[] tests = {"loginTest", "searchTest", "checkoutTest", "profileTest"};
    static int[] totalRuns = {10, 10, 10, 10};
    static int[] failedRuns = {0, 3, 10, 1};


    public static double calcFailRate(int failed, int total) {
        if (total == 0) {
            return 0;
        }
        return (double) failed / total * 100;
    }
    public static String  getStatus(double failRate) {

        if (failRate == 0) {
            return "STABLE";
        } else if (failRate == 100) {
            return "BROKEN";
        } else {
            return "FLAKY";
        }
    }
    public static void printTable(String[] tests, int[] totalRuns, int[] failedRuns) {
        System.out.printf("%-15s %-15s %-15s%n",
                "Test adı", "Uğursuzluq (%)", "Status");

        System.out.println("---------------------------------------------");

        for (int i = 0; i < tests.length; i++) {
            double faiz = calcFailRate(failedRuns[i], totalRuns[i]);
            String status = getStatus(faiz);
            System.out.printf("%-15s %-15.1f %-15s%n",
                    tests[i], faiz, status);
        }
    }
    public static boolean isReleaseBlocked(String[] tests, int[] totalRuns, int[] failedRuns) {
        for (int i = 0; i < tests.length; i++) {

            double faiz = calcFailRate(failedRuns[i], totalRuns[i]);

            if (getStatus(faiz).equals("BROKEN")) {
                return true;
            }
        }
        return false;
    }


    public static void main(String[] args) {
        System.out.println("--- Task7 ---");
        System.out.println(isStrongPassword("leyla123"));
        System.out.println(isStrongPassword("Leyla123"));
        System.out.println("\n");


        System.out.println("--- Task8 --");
        System.out.println("son eded: " + extractNumber("Showing 1-10 of 250 results"));
        System.out.println();


        System.out.println("--- Task9 ---");
        assertTrue(7 > 5, "(7 > 5) Ededlerin muqayisesi");
        assertTrue(7 < 5, "(7 < 5) Ededlerin muqayisesi");
        assertContains("Hello World", "World", "\"Hello World\" - Metnde \"World\" sozun olub olmamasi");
        assertContains("Hello World", "world", "\"Hello World\"- Metnde \"world\" sozun olub olmamasi");
        System.out.println("\n");


        System.out.println("--- Task10 ---");
        printTable(tests, totalRuns, failedRuns);

        if (isReleaseBlocked(tests, totalRuns, failedRuns)) {
            System.out.println("\nRELEASE BLOCKED");
        } else {
            System.out.println("\nRELEASE OK");
        }

    }
}


