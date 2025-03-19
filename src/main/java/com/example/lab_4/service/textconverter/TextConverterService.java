package com.example.lab_4.service.textconverter;

import java.util.List;

public interface TextConverterService {
    List<String> getAllTechnicalNames();
    String getDescription(String technicalName);
    String convertText(String technicalName, String text);
}
