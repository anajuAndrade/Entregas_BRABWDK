package bra.dwbk.aula3;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserServiceImpl userService;

    @GetMapping("user/{login}")
    public ResponseEntity<User> getUser(@PathVariable String login) {
        User user = userService.find(login);

        if (user != null)
            return ResponseEntity.ok(user);

        return ResponseEntity.notFound().build();
    }

    @PostMapping("user")
    public ResponseEntity<User> createUser(@RequestBody User user) {
        userService.add(user);
        return ResponseEntity.ok(user);
    }

    @DeleteMapping("user/{login}")
    public ResponseEntity<String> deleteUser(@PathVariable String login) {
        boolean removed = userService.remove(login);

        if (removed)
            return ResponseEntity.ok("User removido");

        return ResponseEntity.notFound().build();
    }
}