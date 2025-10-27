package cn.edu.hit.homework_back.controller;

import cn.edu.hit.homework_back.entity.Board;
import cn.edu.hit.homework_back.service.BoardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/board")
public class BoardController {

    @Autowired
    private BoardService boardService;

    // 获取所有版块
    @GetMapping("/list")
    public List<Board> listAll() {
        return boardService.listAll();
    }

    // 获取单个版块
    @GetMapping("/{id}")
    public Board get(@PathVariable Long id) {
        return boardService.getById(id);
    }

    // 检查用户是否为管理员
    @GetMapping("/isAdmin")
    public boolean isAdmin(@RequestParam Long userId) {
        return boardService.isAdmin(userId);
    }

    // 创建版块
    @PostMapping("/create")
    public Board create(@RequestParam Long userId, @RequestBody Board board) {
        return boardService.create(userId, board);
    }

    // 更新版块
    @PutMapping("/update")
    public Board update(@RequestParam Long userId, @RequestBody Board board) {
        return boardService.update(userId, board);
    }

    // 删除版块
    @DeleteMapping("/delete/{id}")
    public void delete(@RequestParam Long userId, @PathVariable Long id) {
        boardService.delete(userId, id);
    }
}
