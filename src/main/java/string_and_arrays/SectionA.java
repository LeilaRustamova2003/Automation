package string_and_arrays;

public class SectionA {
    public static void main(String[] args) {

        // A. Nəticəni təxmin edin
        //String s = "QA Automation";
        //1)  s.length()
        //2)  s.indexOf("A")
        //3)  s.substring(3)
        //4)  s.contains("auto")
        //5)  s.replace("A", "*")

        String s = "QA Automation";
        System.out.println(s.length());
        System.out.println(s.indexOf("A"));
        System.out.println(s.substring(3));
        System.out.println(s.contains("auto")); //auto kisicle basladigi ucun false
        System.out.println(s.replace("A", "*"));

        //6)  "a,b,,c".split(",").length
        System.out.println("a,b,,c".split(",").length);

        //7)  "  test  ".trim().length()
        System.out.println("  test  ".trim().length()); // boslugu silir text->4

        //8)  String x = "Java";  x.concat(" 17");  System.out.println(x);
        String x = "Java";
        x.concat(" 17");
        System.out.println(x); //Java
        //Java 17 qaytarmasi ucun x`a menimsetmek lazimdir
        x = x.concat("17");
        System.out.println(x); // Java 17

        //9)  int[] a = {5, 2, 8};  System.out.println(a[a.length - 1]);
        int[] a = {5, 2, 8};
        System.out.println(a[a.length - 1]); //son element

        //10) int[] b = new int[3];  System.out.println(b[1]);
        int[] b = new int[3];
        System.out.println(b[1]); // int default deyeri 0


        //11) String[] c = new String[2];  System.out.println(c[0]);
        String[] c = new String[2];
        System.out.println(c[0]); // string default deyeri null

        //12) "abc".equals("ABC") + " " + "abc".equalsIgnoreCase("ABC")
        System.out.println("abc".equals("ABC") + " " + "abc".equalsIgnoreCase("ABC"));
    }
}
