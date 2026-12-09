package software.ulpgc.kata3.adapters;

import software.ulpgc.kata3.domain.model.User;

import java.time.Instant;
import java.util.List;

public class UserResponseDto {
    public Metadata metadata;
    public List<UserOutputDto> users;

    public static class Metadata {
        public int totalCount;
        public String generatedAt;

        public Metadata(int totalCount) {
            this.totalCount = totalCount;
            this.generatedAt = Instant.now().toString();
        }
    }

    public static class UserOutputDto {
        public String name;
        public String email;
        public String birthday;

        public UserOutputDto(User user) {
            this.name = user.name();
            this.email = user.email();
            this.birthday = user.birthday().toString();
        }
    }

    public UserResponseDto(List<User> users) {
        this.users = users.stream().map(UserOutputDto::new).toList();
        this.metadata = new Metadata(users.size());
    }
}
