package alvitogamestore.data;

public record LoginRequest(String username, String password) {
    public LoginRequest(String username) {
        this(username, "");
    }

    public LoginRequest() {
        this("");
    }

    public void sayHello() {
        System.out.println("Hello, " + this.username);
    }

//    public void setUsername(String username) {
//        this.username = username;
//    }
}
