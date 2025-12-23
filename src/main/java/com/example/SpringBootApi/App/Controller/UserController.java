package com.example.SpringBootApi.App.Controller;


import com.example.SpringBootApi.App.Model.Users;
import com.example.SpringBootApi.App.Services.UserService;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.logging.Logger;

@RestController
@RequestMapping("/user")
public class UserController {
    private UserService userService;


    public UserController(UserService userService) {

        this.userService = userService;
    }

    @GetMapping
    public Collection<Users> getAllUsers()
    {

        return userService.getAllusers();
    }
    @PostMapping
   public ResponseEntity<Users> createUser(@RequestBody Users users)
    {

        Users createdUsers=userService.creatUser(users);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUsers);
    }
    @PutMapping
    public ResponseEntity<Users> updateUser(@RequestBody Users users) {
        System.out.println(users.getEmail());
        Users updateuser=userService.updateUser(users);
        if(updateuser == null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(updateuser);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable int id)
    {
       boolean isDeleted=userService.deleteUser(id);
       if(!isDeleted)
       {
           return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
       }
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    //This is syntax to write multiple endpoints in single URL
//    @GetMapping({"/users","/users/{userId}"})
//    public ResponseEntity<Users> allUsers()
//    {
//        return ResponseEntity.status(HttpStatus.OK).body((Users) userDb.values());
//    }
    @GetMapping("/{userId}")
    public ResponseEntity<Users> getOrders(@PathVariable(value = "userId", required = false) int id)
    {
        Users users=userService.getUsersById(id);
        if(users == null)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(users);
    }

    @GetMapping("/search")
    //we can use multiple @RequestParam
    public ResponseEntity<Collection<Users>> searchUser
            (@RequestParam(required = false,defaultValue = "alice") String name,
             @RequestParam(required = false,defaultValue = "email") String email)
    {
        System.out.println(name);
        //filtering


        return ResponseEntity.status(HttpStatus.OK).body(userService.searchUsers(name,email));
    }

    //can we use pathvariable,requestparam,requestheader within a single API? yes we can use
    @GetMapping("/info/{id}")
    public String getInfo(
            @PathVariable int id,
            @RequestParam String name,
            @RequestHeader("user-agent") String agent)
    {
        return "agent name:" + agent + ":" + id + ":" + name;
    }


}



