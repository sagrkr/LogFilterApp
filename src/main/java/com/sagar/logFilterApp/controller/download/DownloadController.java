package com.sagar.logFilterApp.controller.download;

import com.sagar.logFilterApp.model.request.FilterRequest;
import com.sagar.logFilterApp.service.DownloadService;
import com.sagar.logFilterApp.service.LogFilterService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

@RestController
@RequestMapping("/download")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class DownloadController { // 2. Added the missing class declaration
    private final DownloadService downloadService;

    @PostMapping("/download-log") // 4. Cleaned up the mapping path
    public ResponseEntity<FileSystemResource> downloadLogs(@RequestBody FilterRequest request)
            throws IOException {

        FileSystemResource resource = downloadService.downloadFile(request);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=filtered.log")
                .contentType(MediaType.TEXT_PLAIN)
                .body(resource);
    }
}