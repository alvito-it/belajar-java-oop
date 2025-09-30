package alvitogamestore.application;

import alvitogamestore.data.LoginRequest;
import alvitogamestore.error.ValidationException;
import alvitogamestore.util.ValidationUtil;

public class ValidationApp {
    public static void main(String[] args) {
        LoginRequest loginRequest = new LoginRequest("admin", "admin123");

        try {
            ValidationUtil.validate(loginRequest);
            System.out.println("Data valid");
        } catch (ValidationException | NullPointerException err) {
            System.out.println("Telah terjadi kesalahan. " + err.getMessage());
        } finally {
            System.out.println("Error tidak error, statement ini tetap di eksekusi");
        }

        LoginRequest loginRequest1 = new LoginRequest(null, null);
        ValidationUtil.validateRuntime(loginRequest1);

        // Lebih baik tetap melakukan try-catch agar program tidak berhenti
//        try {
//            LoginRequest loginRequest2 = new LoginRequest(null, null);
//            ValidationUtil.validateRuntime(loginRequest2);
//        } catch (NullPointerException err) {
//            System.out.println("Telah terjadi kesalahan. " + err.getMessage());
//        }
    }
}
