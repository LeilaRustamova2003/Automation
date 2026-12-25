package sinifler.tapsiriq8;
// Tapşırıq 8: LoginForm class-ı: email və password sahələri (private), onları qəbul edən
//constructor və validate() metodu. Metod ilk tapılan xəta mesajını qaytarsın (boş
//email, yanlış format, qısa şifrə), xəta yoxdursa "OK". main-də 4 fərqli LoginForm
//obyekti ilə yoxlayın

public class LoginForm {
    private String email;
    private String password;

    public LoginForm(String email, String password) {
        this.email = email;
        this.password = password;
    }

    // Validation
    public String validate() {

        if (email == null || email.isEmpty()) {
            return "Email bos ola bilmez";
        }

        if (!email.contains("@") || !email.contains(".")) {
            return "Email format yanlisdir";
        }

        if (password == null || password.length() < 8) {
            return "Password en azi 8 simvol olmalidir";
        }
        return "OK";
    }
}
