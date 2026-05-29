package com.system.rest.controllers;

import com.system.rest.entities.MyUserDetails;
import com.system.rest.entities.User;
import com.system.rest.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserService userService;
    @PostMapping("/create")
    //@PreAuthorize("hasRole('ADMIN')")
    public String addUser(@RequestBody User user){
        userService.addUser(user);
        return "User is saved";
    }
    @GetMapping("/all-users")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity getAllUsers(){
        return ResponseEntity.ok(userService.getAll());
    }
    @GetMapping("/users-for-rest")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity getUsersForManager(@RequestParam Long id){
        return ResponseEntity.ok(userService.getByRestid(id));
    }
    @PostMapping("/delete-user")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteUser(@RequestBody User user){
        userService.deleteUser(user);
    }

    @PostMapping("update")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public ResponseEntity updateUser(@RequestBody User user){
        return ResponseEntity.ok(userService.updateUser(user));
    }
    @GetMapping("/api/user/current")
    public ResponseEntity<User> getCurrentUser(@AuthenticationPrincipal MyUserDetails userDetails) {
        if (userDetails == null) {
            return ResponseEntity.status(401).build();
        }
        return ResponseEntity.ok(userDetails.getUser());
    }
    @GetMapping("/current")
    public ResponseEntity<User> getCurrentUser() {
        // Получаем текущего пользователя из SecurityContext
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        Optional<User> user = userService.getUserByUsername(username);
        return ResponseEntity.ok(user.get());
    }
}
