package com.Redis.Implement.Controller;

import java.util.UUID;
import com.Redis.Implement.Dao.UserDao;
import com.Redis.Implement.Model.UserModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserDao userDao;

    @PostMapping
    public ResponseEntity<UserModel> save(@RequestBody UserModel user) {
        user.setUserId(UUID.randomUUID().toString());
        return ResponseEntity.ok(userDao.save(user));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserModel> findById(@PathVariable String userId) {
        UserModel user = userDao.findById(userId);
        return user != null ? ResponseEntity.ok(user) : ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<Map<Object, Object>> findAll() {
        return ResponseEntity.ok(userDao.findAll());
    }

    @PutMapping
    public ResponseEntity<Void> update(@RequestBody UserModel user) {
        userDao.update(user);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> delete(@PathVariable String userId) {
        userDao.delete(userId);
        return ResponseEntity.noContent().build();
    }
}
