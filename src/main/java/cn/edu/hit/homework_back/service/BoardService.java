package cn.edu.hit.homework_back.service;

import cn.edu.hit.homework_back.entity.Board;

import java.util.List;

public interface BoardService {
    List<Board> listAll();
    Board getById(Long id);
    Board create(Long currentUserId, Board board);
    Board update(Long currentUserId, Board board);
    void delete(Long currentUserId, Long id);

    boolean isAdmin(Long userId);  // 判断用户是否是管理员
}
