package cn.edu.hit.homework_back.service.impl;

import cn.edu.hit.homework_back.entity.AnonAccount;
import cn.edu.hit.homework_back.mapper.AnonAccountMapper;
import cn.edu.hit.homework_back.service.AnonAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
public class AnonAccountServiceImpl implements AnonAccountService {

    @Autowired
    private AnonAccountMapper anonAccountMapper;

    private static final int MAX_ACCOUNTS = 5;

    @Override
    public List<AnonAccount> generateAnonAccounts(Long userId) {
        List<AnonAccount> existing = anonAccountMapper.findByUserId(userId);
        int count = existing.size();

        for (int i = count; i < MAX_ACCOUNTS; i++) {
            AnonAccount account = new AnonAccount();
            account.setUserId(userId);
            account.setCode(randomNickname());
            account.setRole("user");
            account.setCreateTime(LocalDateTime.now());

            anonAccountMapper.insert(account);
        }

        return anonAccountMapper.findByUserId(userId);
    }

    @Override
    public List<AnonAccount> listByUser(Long userId) {
        return anonAccountMapper.findByUserId(userId);
    }

    // 生成六位随机字符串
    private String randomNickname() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<6; i++){
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }

    @Override
    public void banAnonAccount(Long id) {
        anonAccountMapper.banById(id);
    }

    @Override
    public void unbanAnonAccount(Long id) {
        anonAccountMapper.unbanById(id);
    }

    @Override
    public void deleteAnonAccount(Long id) {
        anonAccountMapper.deleteById(id);
    }

    @Override
    public AnonAccount getById(Long anonId) {
        return anonAccountMapper.findById(anonId);
    }
}
