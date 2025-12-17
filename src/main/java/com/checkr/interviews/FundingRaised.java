package com.checkr.interviews;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.opencsv.CSVReader;

public class FundingRaised {

    private static final String CSV_FILE = "startup_funding.csv";

    private static final String[] HEADERS = {
        "permalink",
        "company_name",
        "number_employees",
        "category",
        "city",
        "state",
        "funded_date",
        "raised_amount",
        "raised_currency",
        "round"
    };

    public static List<Map<String, String>> where(Map<String, String> options) throws IOException {
        List<Map<String, String>> rows = loadData();

        List<Map<String, String>> results = new ArrayList<>();

        for (Map<String, String> row : rows) {
            if (matches(row, options)) {
                results.add(row);
            }
        }

        return results;
    }

    public static Map<String, String> findBy(Map<String, String> options)
            throws IOException, NoSuchEntryException {

        List<Map<String, String>> rows = loadData();

        for (Map<String, String> row : rows) {
            if (matches(row, options)) {
                return row;
            }
        }

        throw new NoSuchEntryException();
    }

    // =========================
    // Métodos privados (SRP)
    // =========================

    private static List<Map<String, String>> loadData() throws IOException {
        List<Map<String, String>> data = new ArrayList<>();

        try (CSVReader reader = new CSVReader(new FileReader(CSV_FILE))) {
            String[] row;
            boolean headerSkipped = false;

            while ((row = reader.readNext()) != null) {
                if (!headerSkipped) {
                    headerSkipped = true;
                    continue;
                }
                data.add(mapRow(row));
            }
        }

        return data;
    }

    private static Map<String, String> mapRow(String[] row) {
        Map<String, String> mapped = new HashMap<>();
        for (int i = 0; i < HEADERS.length; i++) {
            mapped.put(HEADERS[i], row[i]);
        }
        return mapped;
    }

    private static boolean matches(Map<String, String> row, Map<String, String> filters) {
        for (Map.Entry<String, String> filter : filters.entrySet()) {
            if (!filter.getValue().equals(row.get(filter.getKey()))) {
                return false;
            }
        }
        return true;
    }
}

class NoSuchEntryException extends Exception {}
