package dev.ivanvoloshyn.universityschedule.dto;

import java.util.Set;

public record UserCreateDto(
        String userName,
        String password,
        Set<String> roles
) {
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String userName;
        private String password;
        private Set<String> roles;

        public Builder setUserName(String userName) {
            this.userName = userName;
            return this;
        }

        public Builder withPassword(String password) {
            this.password = password;
            return this;
        }

        public Builder withRoles(Set<String> roles) {
            this.roles = roles;
            return this;
        }

        public UserCreateDto build() {
            return new UserCreateDto(
                    userName, password, roles
            );
        }
    }

}
