package com.sagar.logFilterApp.controller.directory;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/directory")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class DirectoryController {

    @GetMapping("/logs")
    public Map<String, List<String>> fetchDirectory() {
        Map<String, List<String>> genai_apps = new HashMap<>();

        genai_apps.put("AGENTIC_ENGINE",
                List.of("Zookeeper.log", "agentic_engine.log", "kb_data.log"));

        genai_apps.put("logs",
                List.of("tool_catalogue.log"));

        return genai_apps;
    }
}


