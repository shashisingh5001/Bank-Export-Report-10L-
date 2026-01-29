package com.aubanktransactions.service;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UncheckedIOException;
import java.util.stream.Stream;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.aubanktransactions.entity.BankTransaction;
import com.aubanktransactions.repository.BankTransactionRepository;
import com.aubanktransactions.util.PeakResourceMonitor;


@Service
public class CsvExportService {

    private final BankTransactionRepository repository;

    public CsvExportService(BankTransactionRepository repository) {
        this.repository = repository;
    }


    @Transactional(readOnly = true)
    public void export(OutputStream os) throws IOException {

        PeakResourceMonitor monitor = new PeakResourceMonitor();
        monitor.start();

        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(os));

        // Header
        writer.write(String.join(",",
            "Time",
            "Area Name",
            "Device Name",
            "Event Point",
            "Event Description",
            "Event Level",
            "Employee ID",
            "First Name",
            "Last Name",
            "Card Number",
            "Department Name",
            "Reader Name",
            "Verification Mode"
        ));
        writer.newLine();

        long rowCount = 0;

        try (Stream<BankTransaction> stream = repository.streamAllOrdered()) {

            for (BankTransaction t : (Iterable<BankTransaction>) stream::iterator) {

                writer.write(String.join(",",
                    safe(t.getTime()),
                    safe(t.getAreaName()),
                    safe(t.getDeviceName()),
                    safe(t.getEventPoint()),
                    safe(t.getEventDescription()),
                    safe(t.getEventLevel()),
                    safe(t.getEmployeeId()),
                    safe(t.getFirstName()),
                    safe(t.getLastName()),
                    safe(t.getCardNumber()),
                    safe(t.getDepartmentName()),
                    safe(t.getReaderName()),
                    safe(t.getVerificationMode())
                ));
                writer.newLine();

                rowCount++;

                // 🔥 SAMPLE EVERY 5,000 ROWS
                if (rowCount % 5000 == 0) {
                    monitor.sample();
                }
            }
        }

        writer.flush();

        // final sample
        monitor.sample();
        monitor.stopAndLog("CSV");
    }

    private String safe(Object v) {
        if (v == null) return "";
        String s = v.toString().replace("\"", "\"\"");
        return "\"" + s + "\"";
    }
}
