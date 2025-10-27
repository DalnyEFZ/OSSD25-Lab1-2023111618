package cn.edu.hit.homework_back.service.impl;

import cn.edu.hit.homework_back.entity.User;
import cn.edu.hit.homework_back.mapper.UserMapper;
import cn.edu.hit.homework_back.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public boolean register(User user) {
        // 检查学号或手机号是否重复
        if (userMapper.findByStudentId(user.getStudentId()) != null) return false;
        if (userMapper.findByPhone(user.getPhone()) != null) return false;
        return userMapper.insert(user) > 0;
    }

    @Override
    public User login(String studentId, String password) {
        User user = userMapper.findByStudentId(studentId);
        if (user != null && user.getPassword().equals(password)) {
            return user; // 登录成功，不检查 status
        }
        return null;
    }

    @Override
    public List<User> listAll(Long currentUserId) {
        if (!isAdmin(currentUserId)) {
            throw new RuntimeException("权限不足：非管理员无法查看用户列表");
        }
        return userMapper.findAll();
    }

    @Override
    public boolean banUser(Long currentUserId, Long targetUserId) {
        if (!isAdmin(currentUserId)) {
            throw new RuntimeException("权限不足：非管理员无法封禁用户");
        }
        return userMapper.updateStatus(targetUserId, "banned") > 0;
    }

    @Override
    public boolean unbanUser(Long currentUserId, Long targetUserId) {
        if (!isAdmin(currentUserId)) {
            throw new RuntimeException("权限不足：非管理员无法解封用户");
        }
        return userMapper.updateStatus(targetUserId, "normal") > 0;
    }

    @Override
    public boolean isAdmin(Long userId) {
        return userMapper.countAdminByUserId(userId) > 0;
    }

    @Override
    public boolean updateUserInfo(Long userId, User updatedUser) {
        // 获取数据库中原始用户信息
        User existingUser = userMapper.findById(userId);
        if (existingUser == null) {
            throw new RuntimeException("用户不存在");
        }

        // 安全限制：只能修改自己的信息
        if (!userId.equals(updatedUser.getId())) {
            throw new RuntimeException("无权修改他人信息");
        }

        // 检查学号、手机号是否与其他用户冲突
        User userByStudentId = userMapper.findByStudentId(updatedUser.getStudentId());
        if (userByStudentId != null && !userByStudentId.getId().equals(userId)) {
            throw new RuntimeException("学号已被使用");
        }

        User userByPhone = userMapper.findByPhone(updatedUser.getPhone());
        if (userByPhone != null && !userByPhone.getId().equals(userId)) {
            throw new RuntimeException("手机号已被使用");
        }

        // 更新数据库
        return userMapper.updateUserInfo(updatedUser) > 0;
    }

    @Override
    public User findById(Long id) {
        return userMapper.findById(id);
    }
}
