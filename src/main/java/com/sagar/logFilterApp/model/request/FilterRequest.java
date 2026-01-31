package com.sagar.logFilterApp.model.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FilterRequest {
    private String directory;   // AGENTIC_ENGINE / logs
    private String fileName;    // celery.log

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss") // Match the T in your JSON
    private LocalDateTime startTime;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime endTime;
}

