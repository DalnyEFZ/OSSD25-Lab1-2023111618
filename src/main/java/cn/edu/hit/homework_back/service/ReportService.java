package cn.edu.hit.homework_back.service;

import cn.edu.hit.homework_back.entity.Report;

import java.util.List;

public interface ReportService {
    int createReport(Report report);
    List<Report> getAllReports();
    Report getReportById(Long id);
    int markHandled(Long id);
    int deleteReport(Long id);
}
