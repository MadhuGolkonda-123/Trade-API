package in.sb.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import in.sb.main.service.AnalyzeService;

@RestController
@RequestMapping("/api")
public class AnalyzeController {

    @Autowired
    private AnalyzeService service;

    @GetMapping("/analyze/{sector}")
    public String analyze(
            @PathVariable String sector,
            @RequestHeader(value = "Session-Id", required = false) String sessionId) {

        return service.analyze(sector, sessionId);
    }
}