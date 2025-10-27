package cn.edu.hit.homework_back.controller;

import cn.edu.hit.homework_back.entity.User;
import cn.edu.hit.homework_back.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    // 注册
    @PostMapping("/register")
    public String register(@RequestBody User user) {
        return userService.register(user) ? "注册成功" : "注册失败：学号或手机号已存在";
    }

    // 登录
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestParam String studentId, @RequestParam String password) {
        User user = userService.login(studentId, password);
        if (user != null) {
            return ResponseEntity.ok(user); // 登录成功
        } else {
            return ResponseEntity.status(401).body("登录失败：学号或密码错误"); // 401 未授权
        }
    }

    // 判断管理员
    @GetMapping("/isAdmin")
    public boolean isAdmin(@RequestParam Long userId) {
        return userService.isAdmin(userId);
    }

    // 查询所有用户（仅管理员）
    @GetMapping("/list")
    public List<User> listAll(@RequestParam Long userId) {
        return userService.listAll(userId);
    }

    // 封禁用户
    @PostMapping("/ban/{id}")
    public String banUser(@RequestParam Long userId, @PathVariable Long id) {
        return userService.banUser(userId, id) ? "已封禁用户" : "封禁失败";
    }

    // 解封用户
    @PostMapping("/unban/{id}")
    public String unbanUser(@RequestParam Long userId, @PathVariable Long id) {
        return userService.unbanUser(userId, id) ? "已解封用户" : "解封失败";
    }

    // 修改个人信息
    @PutMapping("/update")
    public ResponseEntity<String> updateUserInfo(@RequestParam Long userId, @RequestBody User updatedUser) {
        boolean success = userService.updateUserInfo(userId, updatedUser);
        return success ? ResponseEntity.ok("修改成功") : ResponseEntity.status(403).body("修改失败：无权或信息冲突");
    }

    // 根据用户ID查询个人信息
    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        User user = userService.findById(id);
        if (user != null) {
            return ResponseEntity.ok(user);
        } else {
            return ResponseEntity.status(404).body("用户不存在");
        }
    }
}
