package cn.edu.hit.homework_back.service.impl;

import cn.edu.hit.homework_back.entity.Board;
import cn.edu.hit.homework_back.mapper.BoardMapper;
import cn.edu.hit.homework_back.service.BoardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BoardServiceImpl implements BoardService {

    @Autowired
    private BoardMapper boardMapper;

    @Override
    public List<Board> listAll() {
        return boardMapper.findAll();
    }

    @Override
    public Board getById(Long id) {
        return boardMapper.findById(id);
    }

    @Override
    public Board create(Long currentUserId, Board board) {
        if (!isAdmin(currentUserId)) {
            throw new RuntimeException("权限不足：非管理员无法创建版块");
        }
        board.setCreateTime(LocalDateTime.now());
        boardMapper.insert(board);
        return board;
    }

    @Override
    public Board update(Long currentUserId, Board board) {
        if (!isAdmin(currentUserId)) {
            throw new RuntimeException("权限不足：非管理员无法修改版块");
        }
        boardMapper.update(board);
        return board;
    }

    @Override
    public void delete(Long currentUserId, Long id) {
        if (!isAdmin(currentUserId)) {
            throw new RuntimeException("权限不足：非管理员无法删除版块");
        }
        boardMapper.deleteById(id);
    }

    @Override
    public boolean isAdmin(Long userId) {
        return boardMapper.countAdminByUserId(userId) > 0;
    }
}
