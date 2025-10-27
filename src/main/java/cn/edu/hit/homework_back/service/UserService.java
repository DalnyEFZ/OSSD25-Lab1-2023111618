package cn.edu.hit.homework_back.service;

import cn.edu.hit.homework_back.entity.User;
import java.util.List;

public interface UserService {
    boolean register(User user);
    User login(String studentId, String password);
    List<User> listAll(Long currentUserId);   // 新增 currentUserId 参数
    boolean banUser(Long currentUserId, Long targetUserId);
    boolean unbanUser(Long currentUserId, Long targetUserId);

    boolean isAdmin(Long userId);  // 判断用户是否是管理员
    boolean updateUserInfo(Long userId, User updatedUser);
    User findById(Long id);
}
