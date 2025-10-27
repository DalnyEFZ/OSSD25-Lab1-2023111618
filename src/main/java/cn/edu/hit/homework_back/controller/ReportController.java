package cn.edu.hit.homework_back.controller;

import cn.edu.hit.homework_back.entity.Report;
import cn.edu.hit.homework_back.service.ReportService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/report")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    // 提交举报
    @PostMapping("/add")
    public String addReport(@RequestBody Report report) {
        reportService.createReport(report);
        return "举报提交成功";
    }

    // 查询所有举报
    @GetMapping("/list")
    public List<Report> listReports() {
        return reportService.getAllReports();
    }

    // 标记已处理
    @PostMapping("/handle/{id}")
    public String handleReport(@PathVariable Long id) {
        reportService.markHandled(id);
        return "举报已处理";
    }

    // 删除举报
    @DeleteMapping("/delete/{id}")
    public String deleteReport(@PathVariable Long id) {
        reportService.deleteReport(id);
        return "举报已删除";
    }
}
