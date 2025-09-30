package alvitogamestore.application;

import alvitogamestore.data.LoginRequest;

public class RecordApp {
    public static void main(String[] args) {
        LoginRequest loginRequest = new LoginRequest("devops", "admin123");

        System.out.println(loginRequest);
        System.out.println(loginRequest.username());
        System.out.println(loginRequest.password());

        System.out.println(new LoginRequest());
        System.out.println(new LoginRequest("devops"));
        System.out.println(new LoginRequest("devops", "admin123"));
        new LoginRequest("devops").sayHello();
    }
}
