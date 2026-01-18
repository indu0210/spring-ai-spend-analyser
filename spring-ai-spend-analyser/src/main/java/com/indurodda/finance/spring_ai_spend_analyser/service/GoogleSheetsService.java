package com.indurodda.finance.spring_ai_spend_analyser.service;

import com.google.api.services.sheets.v4.Sheets;
import com.google.api.services.sheets.v4.model.ValueRange;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GoogleSheetsService {
    private final Sheets sheets;

    @Value("${google.sheet.id}")
    private String sheetId;

    public GoogleSheetsService(Sheets sheets) {
        this.sheets = sheets;
    }

    public void appendRow(List<Object> rowData) throws Exception{
        ValueRange body = new ValueRange().setValues(List.of(rowData));
        sheets.spreadsheets().values()
                .append(sheetId, "Sheet1!A:E", body)
                .setValueInputOption("USER_ENTERED")
                .execute();
    }

}
