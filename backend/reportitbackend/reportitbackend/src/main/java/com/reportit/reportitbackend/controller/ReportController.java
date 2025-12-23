package com.reportit.reportitbackend.controller;


import com.reportit.reportitbackend.model.Report;
import com.reportit.reportitbackend.repo.ReportRepo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reports")
public class ReportController {
    private final ReportRepo reportRepo;

    public ReportController(ReportRepo reportRepo) {
        this.reportRepo = reportRepo;
    }

    @PostMapping
    public Report createReport(@RequestBody Report report){
        return reportRepo.save(report);
    }

    @GetMapping
    public List<Report> getAllReports(){
        return reportRepo.findAll();
    }
}
