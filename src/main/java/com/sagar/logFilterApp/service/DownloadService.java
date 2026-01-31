package com.sagar.logFilterApp.service;

import com.sagar.logFilterApp.model.request.FilterRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DownloadService {
    private final LogFilterService logFilterService;

    public FileSystemResource downloadFile(FilterRequest filterRequest) throws IOException {
        List<String> logs = logFilterService.filterLogs(filterRequest);

        Path tempFile = Files.createTempFile("filtered-", ".log");
        Files.write(tempFile, logs, StandardOpenOption.WRITE);

        FileSystemResource resource = new FileSystemResource(tempFile);

        return resource;
    }


}
