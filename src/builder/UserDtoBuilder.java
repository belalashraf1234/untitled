package builder;

import java.time.LocalDate;

public interface UserDtoBuilder {
    UserDtoBuilder withFirstName(String firstName);
    UserDtoBuilder withLastName(String lastName);
    UserDtoBuilder withBirthday(LocalDate birthday);
    UserDtoBuilder withAddress(Address address);
    UserDto build();

    UserDto getUserDto();
}
