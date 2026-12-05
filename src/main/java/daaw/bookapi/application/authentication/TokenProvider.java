package daaw.bookapi.application.authentication;

import daaw.bookapi.domain.entities.User;

public interface TokenProvider {
    String generate(User user);
    String getSubject(String token);
    String getRole(String token);
}
