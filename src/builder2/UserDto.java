package builder2;

import builder.Address;
import builder.UserDtoBuilder;
import builder.UserWebDto;

import java.time.LocalDate;
import java.time.Period;

public class UserDto {
    private  String name;
    private  String address;
    private  String age;

    public String getName() {
        return name;
    }


    public String getAddress() {
        return address;
    }


    public String getAge() {
        return age;
    }

    private void setName(String name) {
        this.name = name;
    }

    private void setAge(String age) {
        this.age = age;
    }

    private void setAddress(String address) {
        this.address = address;
    }

    public static UserDtoBuilder  getBuilder(){
        return new UserDtoBuilder();
    }

    public static class UserDtoBuilder {
        private  String firstName;
        private  String lastName;
        private  String age;
        private  String address;
        private  UserDto dto;

        public UserDtoBuilder withFirstName(String firstName) {
            this.firstName = firstName;
            return this;
        }


        public UserDtoBuilder withLastName(String lastName) {
            this.lastName = lastName;
            return this;
        }


        public UserDtoBuilder withBirthday(LocalDate birthday) {
            Period period = Period.between(birthday, LocalDate.now());
            this.age=Integer.toString(period.getYears());
            return this;

        }


        public UserDtoBuilder withAddress(Address address) {
            this.address=address.getHouseNo()+", "+address.getStreet()+", "+address.getCity()+", "+address.getState();
            return this;

        }




        public UserDto build() {
          this.dto=new UserDto();
          this.dto.setName(this.firstName+" "+this.lastName);
          this.dto.setAddress(this.address);
          this.dto.setAge(this.age);

            return dto;
        }


        public UserDto getUserDto() {
            return dto;
        }
    }
}
