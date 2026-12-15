package dev.ivanvoloshyn.universityschedule.dto;

public record RoomViewDto(
        Long id,
        Long roomNumber,
        String roomName,
        String roomDescription
) {

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Long id;
        private Long roomNumber;
        private String roomName;
        private String roomDescription;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder setRoomNumber(Long roomNumber) {
            this.roomNumber = roomNumber;
            return this;
        }

        public Builder setRoomName(String roomName) {
            this.roomName = roomName;
            return this;
        }

        public Builder setRoomDescription(String roomDescription) {
            this.roomDescription = roomDescription;
            return this;
        }

        public RoomViewDto build() {
            return new RoomViewDto(
                    id,
                    roomNumber,
                    roomName,
                    roomDescription
            );
        }
    }
}
