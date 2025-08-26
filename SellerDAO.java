package com.example.mydropwizardapp;

import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import com.opencsv.exceptions.CsvException; // Import the CsvException class
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class SellerDAO {

    private final String csvFilePath;
    private final Map<String, Seller> sellers;

    public SellerDAO(String csvFilePath) throws IOException, CsvException {
        this.csvFilePath = csvFilePath;
        this.sellers = new ConcurrentHashMap<>();
        loadSellersFromCsv();
    }

    private void loadSellersFromCsv() throws IOException, CsvException {
        try (CSVReader reader = new CSVReader(new FileReader(csvFilePath))) {
            List<String[]> records = reader.readAll();
            // To skip header row if it exists
            if (records.size() > 0 && records.get(0)[0].equalsIgnoreCase("seller_ID")) {
                records = records.subList(1, records.size());
            }

            for (String[] record : records) {
                if (record.length >= 5) {
                    Seller seller = new Seller(record[0], record[1], record[2], record[3], record[4]);
                    sellers.put(seller.getSeller_ID(), seller);
                }
            }
        }
    }

    private void writeSellersToCsv() throws IOException {
        try (CSVWriter writer = new CSVWriter(new FileWriter(csvFilePath))) {
            String[] header = {"seller_ID", "name", "city", "state", "phone"};
            writer.writeNext(header);

            for (Seller seller : sellers.values()) {
                String[] record = {
                        seller.getSeller_ID(),
                        seller.getName(),
                        seller.getCity(),
                        seller.getState(),
                        seller.getPhone()
                };
                writer.writeNext(record);
            }
        }
    }

    public Seller create(Seller newSeller) throws IOException {
        String newId = UUID.randomUUID().toString();
        newSeller.setSeller_ID(newId);
        sellers.put(newId, newSeller);
        writeSellersToCsv();
        return newSeller;
    }

    public Optional<Seller> findById(String id) {
        return Optional.ofNullable(sellers.get(id));
    }

    public List<Seller> findAll() {
        return sellers.values().stream().collect(Collectors.toList());
    }

    public Optional<Seller> update(String id, Seller updatedSeller) throws IOException {
        if (!sellers.containsKey(id)) {
            return Optional.empty();
        }
        updatedSeller.setSeller_ID(id);
        sellers.put(id, updatedSeller);
        writeSellersToCsv();
        return Optional.of(updatedSeller);
    }

    public boolean delete(String id) throws IOException {
        if (!sellers.containsKey(id)) {
            return false;
        }
        sellers.remove(id);
        writeSellersToCsv();
        return true;
    }
}