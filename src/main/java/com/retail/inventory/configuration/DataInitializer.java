package com.retail.inventory.configuration;

import com.retail.inventory.model.*;
import com.retail.inventory.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final WarehouseRepository warehouseRepository;
    private final StockEntryRepository stockEntryRepository;
    private final StockMovementRepository stockMovementRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        log.info("Checking database state...");

        // One-time migration: hash any plain-text passwords (existing installs before BCrypt)
        userRepository.findAll().forEach(user -> {
            String pwd = user.getPassword();
            if (pwd != null && !pwd.startsWith("$2")) {
                user.setPassword(passwordEncoder.encode(pwd));
                userRepository.save(user);
                log.info("Migrated password for user: {}", user.getUsername());
            }
        });

        if (userRepository.count() == 0) {
            log.info("Populating default users with hashed passwords...");
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole("ADMIN");
            admin.setFullName("System Administrator");

            User manager = new User();
            manager.setUsername("manager");
            manager.setPassword(passwordEncoder.encode("manager123"));
            manager.setRole("MANAGER");
            manager.setFullName("Store Manager");

            User staff = new User();
            staff.setUsername("staff");
            staff.setPassword(passwordEncoder.encode("staff123"));
            staff.setRole("STAFF");
            staff.setFullName("Staff Member");

            userRepository.saveAll(Arrays.asList(admin, manager, staff));
        }

        long count = categoryRepository.count();
        log.debug("Current category count: {}", count);

        if (count > 0) {
            log.info("Categories already populated. Skipping remaining data init.");
            return;
        }

        log.info("Populating dummy data...");

        Category electronics = new Category();
        electronics.setCategoryName("Electronics");
        Category clothing = new Category();
        clothing.setCategoryName("Clothing");
        Category groceries = new Category();
        groceries.setCategoryName("Groceries");
        categoryRepository.saveAll(Arrays.asList(electronics, clothing, groceries));

        Warehouse mainWh = new Warehouse();
        mainWh.setName("Central Hub");
        mainWh.setLocation("New York");
        Warehouse storeA = new Warehouse();
        storeA.setName("Downtown Branch");
        storeA.setLocation("California");
        warehouseRepository.saveAll(Arrays.asList(mainWh, storeA));

        Product phone = new Product();
        phone.setProductName("iPhone 15 Pro");
        phone.setDescription("Apple iPhone 15 Pro 256GB Titanium");
        phone.setCategory(electronics);
        Product laptop = new Product();
        laptop.setProductName("MacBook Air M3");
        laptop.setDescription("13-inch MacBook Air with M3 chip");
        laptop.setCategory(electronics);
        Product tshirt = new Product();
        tshirt.setProductName("Organic Cotton Tee");
        tshirt.setDescription("Premium white organic cotton t-shirt");
        tshirt.setCategory(clothing);
        productRepository.saveAll(Arrays.asList(phone, laptop, tshirt));

        StockEntry entry1 = new StockEntry();
        entry1.setProduct(phone);
        entry1.setWarehouse(mainWh);
        entry1.setQuantity(50);
        StockEntry entry2 = new StockEntry();
        entry2.setProduct(laptop);
        entry2.setWarehouse(mainWh);
        entry2.setQuantity(30);
        stockEntryRepository.saveAll(Arrays.asList(entry1, entry2));

        StockMovement mov1 = new StockMovement();
        mov1.setProduct(phone);
        mov1.setWarehouse(storeA);
        mov1.setQuantity(10);
        mov1.setMovementType(MovementType.IN);
        stockMovementRepository.save(mov1);

        log.info("Database initialized successfully.");
    }
}
