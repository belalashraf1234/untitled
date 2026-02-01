package builder;

import java.time.LocalDate;
import java.time.Period;

public class UserWebDtoBuilder implements  UserDtoBuilder{

    private  String firstName;
    private  String lastName;
    private  String age;
    private  String address;
    private  UserWebDto dto;
    @Override
    public UserDtoBuilder withFirstName(String firstName) {
       this.firstName = firstName;
       return this;
    }

    @Override
    public UserDtoBuilder withLastName(String lastName) {
       this.lastName = lastName;
       return this;
    }

    @Override
    public UserDtoBuilder withBirthday(LocalDate birthday) {
        Period period = Period.between(birthday, LocalDate.now());
        this.age=Integer.toString(period.getYears());
        return this;

    }

    @Override
    public UserDtoBuilder withAddress(Address address) {
        this.address=address.getHouseNo()+", "+address.getStreet()+", "+address.getCity()+", "+address.getState();
        return this;

    }



    @Override
    public UserDto build() {
        dto=new UserWebDto(firstName+" "+lastName,address,age);
        return dto;
    }

    @Override
    public UserDto getUserDto() {

        return dto;
    }
}
