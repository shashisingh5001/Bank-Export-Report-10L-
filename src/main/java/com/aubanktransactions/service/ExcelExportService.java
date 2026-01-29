package com.aubanktransactions.service;

import java.io.IOException;
import java.io.OutputStream;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.aubanktransactions.entity.BankTransaction;
import com.aubanktransactions.repository.BankTransactionRepository;
import com.aubanktransactions.util.PeakResourceMonitor;

import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;

@Service
public class ExcelExportService {

    private final BankTransactionRepository repository;

    public ExcelExportService(BankTransactionRepository repository) {
        this.repository = repository;
    }


    @Transactional(readOnly = true)
    public void export(OutputStream os) throws IOException {

        PeakResourceMonitor monitor = new PeakResourceMonitor();
        monitor.start();

        SXSSFWorkbook workbook = new SXSSFWorkbook(100);
        Sheet sheet = workbook.createSheet("Transactions");

        // Header style
        CellStyle headerStyle = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBold(true);
        headerStyle.setFont(font);
        headerStyle.setAlignment(HorizontalAlignment.CENTER);
        headerStyle.setBorderBottom(BorderStyle.THIN);
        headerStyle.setBorderTop(BorderStyle.THIN);
        headerStyle.setBorderLeft(BorderStyle.THIN);
        headerStyle.setBorderRight(BorderStyle.THIN);

        String[] headers = {
            "Time","Area Name","Device Name","Event Point",
            "Event Description","Event Level","Employee ID",
            "First Name","Last Name","Card Number",
            "Department Name","Reader Name","Verification Mode"
        };

        Row headerRow = sheet.createRow(0);
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
            sheet.setColumnWidth(i, 5000);
        }

        sheet.createFreezePane(0, 1);

        int rowIdx = 1;
        int rowCount = 0;

        try (Stream<BankTransaction> stream = repository.streamAllOrdered()) {

            for (BankTransaction t : (Iterable<BankTransaction>) stream::iterator) {

                Row r = sheet.createRow(rowIdx++);
                r.createCell(0).setCellValue(String.valueOf(t.getTime()));
                r.createCell(1).setCellValue(t.getAreaName());
                r.createCell(2).setCellValue(t.getDeviceName());
                r.createCell(3).setCellValue(t.getEventPoint());
                r.createCell(4).setCellValue(t.getEventDescription());
                r.createCell(5).setCellValue(t.getEventLevel());
                r.createCell(6).setCellValue(t.getEmployeeId());
                r.createCell(7).setCellValue(t.getFirstName());
                r.createCell(8).setCellValue(t.getLastName());
                r.createCell(9).setCellValue(t.getCardNumber());
                r.createCell(10).setCellValue(t.getDepartmentName());
                r.createCell(11).setCellValue(t.getReaderName());
                r.createCell(12).setCellValue(t.getVerificationMode());

                rowCount++;

                if (rowCount % 3000 == 0) {
                    monitor.sample();
                }
            }
        }

        workbook.write(os);
        workbook.dispose();

        // final sample
        monitor.sample();
        monitor.stopAndLog("EXCEL");
    }

}