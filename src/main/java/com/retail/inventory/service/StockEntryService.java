package com.retail.inventory.service;

import com.retail.inventory.model.StockEntry;
import com.retail.inventory.repository.StockEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class StockEntryService {

    @Autowired
    private StockEntryRepository stockEntryRepository;

    public StockEntry addStockEntry(StockEntry stockEntry) {
        return stockEntryRepository.save(stockEntry);
    }

    public List<StockEntry> getAllStockEntries() {
        return stockEntryRepository.findAll();
    }

    public Optional<StockEntry> getStockEntryById(Long id) {
        return stockEntryRepository.findById(id);
    }
}
