package cn.edu.hit.homework_back.service;

import cn.edu.hit.homework_back.entity.AnonAccount;
import java.util.List;

public interface AnonAccountService {
    List<AnonAccount> generateAnonAccounts(Long userId); // 为用户生成最多5个匿名账号
    List<AnonAccount> listByUser(Long userId);           // 查询用户所有匿名账号
    void banAnonAccount(Long id);
    void unbanAnonAccount(Long id);
    void deleteAnonAccount(Long id);
    AnonAccount getById(Long anonId);
}