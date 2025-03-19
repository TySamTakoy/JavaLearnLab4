package com.example.lab_4.textconverter.wreduser;

import com.example.lab_4.textconverter.TextConverter;
import org.springframework.stereotype.Component;

@Component
public class Wreduser implements TextConverter {

    @Override
    public String convert(String text) {
        return text.replaceAll("\\s", "");
    }

    @Override
    public String getTechnicalName() {
        return "wreduser";
    }

    @Override
    public String toString() {
        return "Wreduser: удаление всех whitespace символов";
    }
}
