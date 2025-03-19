package com.example.lab_4.textconverter.capitalizing;

import com.example.lab_4.textconverter.TextConverter;
import org.springframework.stereotype.Component;

@Component
public class Capitalizing implements TextConverter {

    @Override
    public String convert(String text) {
        return text.toUpperCase();
    }

    @Override
    public String getTechnicalName() {
        return "capitalizing";
    }

    @Override
    public String toString() {
        return "Capitalizing: перевод текста в заглавные буквы";
    }
}
