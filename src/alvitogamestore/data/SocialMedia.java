package alvitogamestore.data;

class SocialMedia {
    String name;
}

final class Twitter extends SocialMedia {
    final void login(String username, String password) {
        // Login logic
    }
}

// ERROR
// class X extends Twitter {
    // ERROR
    //void login(String username, String password) {
        // Login logic
    // }
// }

