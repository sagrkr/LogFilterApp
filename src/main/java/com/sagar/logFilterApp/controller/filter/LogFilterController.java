package com.sagar.logFilterApp.controller.filter;

import com.sagar.logFilterApp.model.request.FilterRequest;
import com.sagar.logFilterApp.model.response.FilterResponse;
import com.sagar.logFilterApp.service.LogFilterService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/filter")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class LogFilterController {

    private final LogFilterService logFilterService;

    @PostMapping("/preview")
    public FilterResponse preview(@RequestBody FilterRequest filterRequest) {
        try {
            List<String> logs = logFilterService.filterLogs(filterRequest);
            return FilterResponse.builder()
                    .flag(true)
                    .logs(logs)
                    .build();
        } catch (Exception e) {
            return FilterResponse.builder()
                    .flag(false)
                    .logs(List.of())
                    .build();
        }
    }
}
