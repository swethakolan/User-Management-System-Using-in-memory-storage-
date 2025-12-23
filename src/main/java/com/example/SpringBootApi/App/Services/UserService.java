package com.example.SpringBootApi.App.Services;

import com.example.SpringBootApi.App.Exceptions.UserNotFoundException;
import com.example.SpringBootApi.App.Model.Users;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserService {
    private Map<Integer, Users> userDb=new HashMap<>();
    private final Logger logger= LoggerFactory.getLogger(UserService.class);

    public Users creatUser(Users users) {
        logger.trace("Created...... user");
        logger.debug("created...... user");
        logger.info("created...... user");
        logger.warn("created...... user");
        logger.error("created...... user");
        System.out.println(users.getEmail());
        userDb.putIfAbsent(users.getId(), users);
        return users;
    }

    public Users updateUser(Users users) {
        if (!userDb.containsKey(users.getId())) {
            throw new UserNotFoundException("user with id " + users.getId() + "not found");

        }
        userDb.put(users.getId(), users);
        return users;
    }

    public boolean deleteUser(int id) {
        if(!userDb.containsKey(id))
            throw new UserNotFoundException("User with id " +  id  +  "   not found ");
        userDb.remove(id);

        return true;
    }

    public Collection<Users> getAllusers() {
        if(userDb.isEmpty())
        {
            throw new NullPointerException("Database is empty");
        }
        return userDb.values();
    }

    public Users getUsersById(int id) {
        return userDb.get(id);
    }

    public List<Users> searchUsers(String name, String email) {
        List<Users> user=userDb.values().stream().filter(u-> u.getName().equalsIgnoreCase(name))
                .filter(u-> u.getEmail().equalsIgnoreCase(email))
                .toList();
        return user;
    }
}
