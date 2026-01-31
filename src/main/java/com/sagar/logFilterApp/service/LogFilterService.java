package com.sagar.logFilterApp.service;

import com.sagar.logFilterApp.model.request.FilterRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

@Service
public class LogFilterService {

    private static final String BASE_PATH = "src/main/resources/genapps_api/";

    public List<String> filterLogs(FilterRequest request) throws IOException {

        Path logPath = Paths.get(
                BASE_PATH,
                request.getDirectory(),
                request.getFileName()
        );

        if (!Files.exists(logPath)) {
            throw new FileNotFoundException("Log file not found");
        }

        List<String> filteredLines = new ArrayList<>();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        try (Stream<String> lines = Files.lines(logPath)) {
            lines.forEach(line -> {
                try {
                    // Example log format:
                    // 2025-01-30 10:15:22 INFO Something happened
                    String timestampStr = line.substring(0, 19);
                    LocalDateTime logTime =
                            LocalDateTime.parse(timestampStr, formatter);

                    if (!logTime.isBefore(request.getStartTime()) &&
                            !logTime.isAfter(request.getEndTime())) {
                        filteredLines.add(line);
                    }
                } catch (Exception ignored) {
                    // skip malformed lines
                }
            });
        }

        return filteredLines;
    }
}

