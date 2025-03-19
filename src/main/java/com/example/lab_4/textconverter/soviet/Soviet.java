package com.example.lab_4.textconverter.soviet;

import com.example.lab_4.textconverter.TextConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Soviet implements TextConverter {

    private final TextConverter wreduser;
    private final TextConverter capitalizing;

    @Autowired
    public Soviet(TextConverter wreduser, TextConverter capitalizing) {
        this.wreduser = wreduser;
        this.capitalizing = capitalizing;
    }

    @Override
    public String convert(String text) {
        String[] words = text.split("\\s+");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            if (!word.isEmpty()) {
                result.append(word.charAt(0));
            }
        }
        String capitalized = capitalizing.convert(result.toString());
        return wreduser.convert(capitalized);
    }

    @Override
    public String getTechnicalName() {
        return "soviet";
    }

    @Override
    public String toString() {
        return "Soviet: убирает все буквы кроме заглавной, удаляет whitespace и переводит в верхний регистр";
    }
}
