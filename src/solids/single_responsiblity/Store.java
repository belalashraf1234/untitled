package solids.single_responsiblity;

import java.util.HashMap;

public class Store {

    private static final HashMap<String, String> users = new HashMap<>();

    public void save(String user) {
        users.put(user, user);
    }

    public void delete(String user) {
        users.remove(user);
    }

    public void update(String user) {
        users.put(user, user);
    }

    public String getUser(String user) {
        return users.get(user);
    }

}
