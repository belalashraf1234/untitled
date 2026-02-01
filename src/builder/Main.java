import builder.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    User user=createUser();
    UserDtoBuilder builder=new UserWebDtoBuilder();
    UserDto userDto=director(builder,user);
    IO.println(userDto);
}
private static  UserDto director(UserDtoBuilder builder,User user) {
   return builder.withFirstName(user.getFirstName()).
    withLastName(user.getLastName()).
    withAddress(user.getAddress()).withBirthday(user.getDOB())
            .build();

}
public static User createUser() {
    User user = new User();
    user.setDOB(LocalDate.of(1960, 5, 6));
    user.setFirstName("Ron");
    user.setLastName("Swanson");
    Address address = new Address();
    address.setHouseNo("100");
    address.setStreet("State Street");
    address.setCity("Pawnee");
    address.setState("Indiana");
    address.setZipcode("47998");
    user.setAddress(address);
    return user;
}