package com.retail.inventory.controller;

import com.retail.inventory.model.StockEntry;
import com.retail.inventory.service.StockEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/stockEntries")
public class StockEntryController {

    @Autowired
    private StockEntryService stockEntryService;

    @PostMapping
    public ResponseEntity<StockEntry> addStockEntry(@RequestBody StockEntry stockEntry) {
        if (stockEntry == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(stockEntryService.addStockEntry(stockEntry), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<StockEntry>> getAllStockEntries() {
        List<StockEntry> entries = stockEntryService.getAllStockEntries();
        if (entries.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(entries, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StockEntry> getStockEntryById(@PathVariable Long id) {
        return stockEntryService.getStockEntryById(id)
                .map(entry -> new ResponseEntity<>(entry, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
}
