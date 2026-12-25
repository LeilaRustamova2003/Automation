package sinifler.tapsiriq5_6;
// Tapşırıq 5: Bug class-ı: id (avtomatik, static sayğacla), başlıq, severity
//(CRITICAL/MAJOR/MINOR), status (OPEN ilə başlayır). Metodlar: assignTo(String
//dev), resolve(), reopen() — reopen() yalnız RESOLVED statusundan mümkün olsun.

// Tapşırıq 6: Bug[] massivi üzərində: açıq bug-ların sayı, CRITICAL açıq bug varsa
//RELEASE BLOCKED, hər severity üzrə statistika
public class Bug {

    //Statig saygac - her yeni bug yaraldiqda artir
    private static int saygac = 0;

    private int id;
    private String basliq;
    private String severity;
    private String status;
    private String developer;

    public Bug(String basliq, String severity) {
        saygac++;
        this.id = saygac;
        this.basliq = basliq;
        this.severity = severity;
        this.status = "OPEN";
    }

    public void assignTo(String dev) {
        this.developer = dev;
        System.out.println("Bug " + id + " " + dev + " developere teyin edildi");
    }


    public void resolve() {
        status = "RESOLVED";
        System.out.println("Bug " + id + " hell edildi");
    }


    public void reopen() {
        if (status.equals("RESOLVED")) {
            status = "OPEN";
            System.out.println("Bug " + id + " yeniden acildi");
        } else {
            System.out.println("Yalniz RESOLVED statusunda olan Bug yaniden acila biler");
        }
    }

    public void showInfo() {
        System.out.println("ID: " + id);
        System.out.println("Basliq: " + basliq);
        System.out.println("Severity: " + severity);
        System.out.println("Status: " + status);
        System.out.println("Developer: " + developer);
        System.out.println("------------------------");
    }

    public String getSeverity() {
        return severity;
    }

    public String getStatus() {
        return status;
    }
}
