package userregistrationservice;

import java.util.ArrayList;
import java.util.List;

public class InMemoryUserRepository implements UserRepository {
    private final List<User> users = new ArrayList<>();

    public boolean existsByUsername(String username){
        for(User user : users){
            if(user.getUsername().equals(username)){
                return true;
            }
        }

        return false;
    }

    public boolean existsByEmail(String email){
        for(User user: users){
            if(user.getEmail().equals(email)){
                return true;
            }
        }

        return false;
    }

    public User save(User user){
        users.add(user);
        return user;
    }
}
