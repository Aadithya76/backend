package com.retail.inventory.service;

import com.retail.inventory.model.Warehouse;
import com.retail.inventory.repository.WarehouseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class WarehouseService {

    @Autowired
    private WarehouseRepository warehouseRepository;

    public Warehouse addWarehouse(Warehouse warehouse) {
        return warehouseRepository.save(warehouse);
    }

    public List<Warehouse> getAllWarehouses() {
        return warehouseRepository.findAll();
    }

    public Optional<Warehouse> getWarehouseById(Long id) {
        return warehouseRepository.findById(id);
    }

    public Warehouse updateWarehouse(Long id, Warehouse warehouseDetails) {
        Warehouse warehouse = warehouseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Warehouse not found with id " + id));
        warehouse.setName(warehouseDetails.getName());
        warehouse.setLocation(warehouseDetails.getLocation());
        return warehouseRepository.save(warehouse);
    }

    public List<Warehouse> getWarehousesByLocation(String location) {
        return warehouseRepository.findByLocation(location);
    }

    public List<Warehouse> getWarehouseByLocationAndName(String location, String name) {
        return warehouseRepository.findByLocationAndName(location, name);
    }

    public void deleteWarehouse(Long id) {
        if (!warehouseRepository.existsById(id)) {
            throw new com.retail.inventory.exception.ResourceNotFoundException("Warehouse not found with id " + id);
        }
        warehouseRepository.deleteById(id);
    }
}
