package dev.ivanvoloshyn.universityschedule.dto;

public record DepartmentViewDto(
     Long id,
     String departmentName,
     String departmentDescription
){

    public static Builder builder() {
        return new Builder();
    }
    public static class Builder{
        private Long id;

        private String departmentName;

        private String departmentDescription;
        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder withDepartmentName(String departmentName) {
            this.departmentName = departmentName;
            return this;
        }

        public Builder withDepartmentDescription(String departmentDescription) {
            this.departmentDescription = departmentDescription;
            return this;
        }

        public DepartmentViewDto build(){
            return new DepartmentViewDto(
                id,
                departmentName,
                departmentDescription
            );

        }
    }

}
