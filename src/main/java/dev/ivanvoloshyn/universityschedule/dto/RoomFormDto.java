package dev.ivanvoloshyn.universityschedule.dto;

public record RoomFormDto(
        Long roomNumber,
        String name,
        String description
) {
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Long roomNumber;
        private String name;
        private String description;

        public Builder setRoomNumber(Long number) {
            this.roomNumber = number;
            return this;
        }

        public Builder setName(String roomName) {
            this.name = roomName;
            return this;
        }

        public Builder setDescription(String roomDescription) {
            this.description = roomDescription;
            return this;
        }

        public RoomFormDto build() {
            return new RoomFormDto(roomNumber, name, description);
        }
    }
}
