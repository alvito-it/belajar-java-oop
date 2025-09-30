package alvitogamestore.application;

import alvitogamestore.data.CreateUserRequest;
import alvitogamestore.util.ValidationUtil;


public class ReflectionApp {
    public static void main(String[] args) {
        CreateUserRequest request = new CreateUserRequest();
        request.setUsername("admin");
        request.setPassword("admin123");

        ValidationUtil.validationReflection(request);
    }
}
