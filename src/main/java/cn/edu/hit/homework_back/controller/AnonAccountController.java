package cn.edu.hit.homework_back.controller;

import cn.edu.hit.homework_back.entity.AnonAccount;
import cn.edu.hit.homework_back.service.AnonAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//匿名账号接口
@RestController
@RequestMapping("/api/anon")
public class AnonAccountController {

    @Autowired
    private AnonAccountService anonAccountService;

    // 为用户生成匿名账号（最多5个）
    @PostMapping("/generate/{userId}")
    public List<AnonAccount> generate(@PathVariable Long userId) {
        return anonAccountService.generateAnonAccounts(userId);
    }

    // 查询某用户所有匿名账号
    @GetMapping("/list/{userId}")
    public List<AnonAccount> list(@PathVariable Long userId) {
        return anonAccountService.listByUser(userId);
    }

    // 封禁匿名账号
    @PostMapping("/ban/{id}")
    public String ban(@PathVariable Long id) {
        anonAccountService.banAnonAccount(id);
        return "封禁成功";
    }

    // 解封匿名账号
    @PostMapping("/unban/{id}")
    public String unban(@PathVariable Long id) {
        anonAccountService.unbanAnonAccount(id);
        return "解封成功";
    }

    // 删除匿名账号
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        anonAccountService.deleteAnonAccount(id);
        return "删除成功";
    }

    // 根据匿名账号ID查询
    @GetMapping("/{anonId}")
    public AnonAccount getAnonAccount(@PathVariable Long anonId) {
        return anonAccountService.getById(anonId);
    }
}
