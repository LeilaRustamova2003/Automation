package sinifler.tapsiriq5_6;

public class Main {
    public static void main(String[] args) {

        Bug bug1 = new Bug("Login islemir", "CRITICAL");
        Bug bug2 = new Bug("Button rengi sehvdir", "MINOR");
        Bug bug3 = new Bug("Payment xetasi", "MAJOR");
        Bug bug4 = new Bug("Password xetasi", "CRITICAL");
        Bug bug5 = new Bug("Profil acilmir", "MINOR");

        bug1.assignTo("Amine");
        bug2.assignTo("Leyla");

        bug1.resolve();
        bug1.reopen();

        bug2.reopen();

        bug1.showInfo();
        bug2.showInfo();


        // Tapsiriq 6
        Bug[] buglar = {bug1, bug2, bug3, bug4, bug5};

        int aciqBugSayi = 0;
        int criticalSayi = 0;
        int majorSayi = 0;
        int minorSayi = 0;

        boolean releaseBlocked = false;

        for (Bug bug : buglar) {
            if (bug.getStatus().equals("OPEN")) {
                aciqBugSayi++;

                if (bug.getSeverity().equals("CRITICAL")) {
                    releaseBlocked = true;
                }
            }
            if (bug.getSeverity().equals("CRITICAL")) {
                criticalSayi++;
            } else if (bug.getSeverity().equals("MAJOR")) {
                majorSayi++;
            } else if (bug.getSeverity().equals("MINOR")) {
                minorSayi++;
            }
        }

        System.out.println("\n--- BUG STATISTIKASI ---");
        System.out.println("Aciq buglarin sayi: " + aciqBugSayi);

        if (releaseBlocked) {
            System.out.println("RELEASE BLOCKED");
        } else {
            System.out.println("RELEASE READY");
        }

        System.out.println("CRITICAL: " + criticalSayi);
        System.out.println("MAJOR: " + majorSayi);
        System.out.println("MINOR: " + minorSayi);

    }
}
