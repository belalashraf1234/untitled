package solids.single_responsiblity;

public class UserPresitience {
    Store store=new Store();
    public void saveUser(String user){
        store.save(user);
    }
 
}
