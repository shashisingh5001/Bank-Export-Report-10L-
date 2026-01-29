package com.aubanktransactions.controller;

import java.io.IOException;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.aubanktransactions.service.CsvExportService;
import com.aubanktransactions.service.ExcelExportService;

import jakarta.servlet.http.HttpServletResponse;

@Controller
public class ExportController {

    private final CsvExportService csvService;
    private final ExcelExportService excelService;

    public ExportController(CsvExportService csvService,
                            ExcelExportService excelService) {
        this.csvService = csvService;
        this.excelService = excelService;
    }

    @GetMapping("/export")
    public void export(
            @RequestParam String type,
            HttpServletResponse response) throws IOException {

        if ("csv".equalsIgnoreCase(type)) {
            response.setContentType("text/csv");
            response.setHeader("Content-Disposition",
                    "attachment; filename=transactions.csv");
            csvService.export(response.getOutputStream());
        } else {
            response.setContentType(
              "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setHeader("Content-Disposition",
                    "attachment; filename=transactions.xlsx");
            excelService.export(response.getOutputStream());
        }
    }
}


