package com.example.lab_4.service.textconverter.rest;

import com.example.lab_4.service.textconverter.TextConverterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/text-converter")
public class TextConverterController {

    private final TextConverterService textConverterService;

    @Autowired
    public TextConverterController(TextConverterService textConverterService) {
        this.textConverterService = textConverterService;
    }

    @GetMapping("/technical-names")
    public List<String> getAllTechnicalNames() {
        return textConverterService.getAllTechnicalNames();
    }

    @GetMapping("/description/{technicalName}")
    public String getDescription(@PathVariable String technicalName) {
        return textConverterService.getDescription(technicalName);
    }

    @PostMapping("/convert")
    public String convertText(@RequestParam String technicalName, @RequestBody String text) {
        return textConverterService.convertText(technicalName, text);
    }
}
