package cn.edu.hit.homework_back.service.impl;

import cn.edu.hit.homework_back.entity.Report;
import cn.edu.hit.homework_back.mapper.ReportMapper;
import cn.edu.hit.homework_back.service.ReportService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReportServiceImpl implements ReportService {

    private final ReportMapper reportMapper;

    public ReportServiceImpl(ReportMapper reportMapper) {
        this.reportMapper = reportMapper;
    }

    @Override
    public int createReport(Report report) {
        return reportMapper.insertReport(report);
    }

    @Override
    public List<Report> getAllReports() {
        return reportMapper.selectAllReports();
    }

    @Override
    public Report getReportById(Long id) {
        return reportMapper.selectById(id);
    }

    @Override
    public int markHandled(Long id) {
        return reportMapper.updateHandled(id, 1);
    }

    @Override
    public int deleteReport(Long id) {
        return reportMapper.deleteById(id);
    }
}
