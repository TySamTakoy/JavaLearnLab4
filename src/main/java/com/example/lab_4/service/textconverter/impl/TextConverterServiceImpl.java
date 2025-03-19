package com.example.lab_4.service.textconverter.impl;

import com.example.lab_4.service.textconverter.TextConverterService;
import com.example.lab_4.textconverter.TextConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class TextConverterServiceImpl implements TextConverterService {

    private final Map<String, TextConverter> converters;

    @Autowired
    public TextConverterServiceImpl(List<TextConverter> converters) {
        this.converters = converters.stream()
                .collect(Collectors.toMap(TextConverter::getTechnicalName, converter -> converter));
    }

    @Override
    public List<String> getAllTechnicalNames() {
        return converters.values().stream()
                .map(TextConverter::getTechnicalName)
                .collect(Collectors.toList());
    }

    @Override
    public String getDescription(String technicalName) {
        TextConverter converter = converters.get(technicalName);
        return converter != null ? converter.toString() : "Converter not found";
    }

    @Override
    public String convertText(String technicalName, String text) {
        TextConverter converter = converters.get(technicalName);
        return converter != null ? converter.convert(text) : "Converter not found";
    }
}
