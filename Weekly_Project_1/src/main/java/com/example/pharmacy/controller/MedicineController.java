package com.example.pharmacy.controller;

import com.example.pharmacy.model.Medicine;
import com.example.pharmacy.service.MedicineService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medicines")
public class MedicineController {

    private final MedicineService medicineService;

    public MedicineController(MedicineService medicineService) {
        this.medicineService = medicineService;
    }

    @PostMapping
    public ResponseEntity<Medicine> create(@Valid @RequestBody Medicine medicine) {
        return new ResponseEntity<>(medicineService.addMedicine(medicine), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Medicine>> getAll() {
        return ResponseEntity.ok(medicineService.getAllMedicines());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        Medicine medicine = medicineService.getMedicineById(id);
        if (medicine == null) {
            return new ResponseEntity<>("Medicine not found with id " + id, HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(medicine);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @Valid @RequestBody Medicine medicine) {
        Medicine updated = medicineService.updateMedicine(id, medicine);
        if (updated == null) {
            return new ResponseEntity<>("Medicine not found with id " + id, HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        boolean deleted = medicineService.deleteMedicine(id);
        if (!deleted) {
            return new ResponseEntity<>("Medicine not found with id " + id, HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok("Medicine deleted successfully");
    }

    // /api/medicines/search?name=para
    @GetMapping("/search")
    public ResponseEntity<List<Medicine>> search(@RequestParam String name) {
        return ResponseEntity.ok(medicineService.searchByName(name));
    }

    // /api/medicines/low-stock?threshold=10
    @GetMapping("/low-stock")
    public ResponseEntity<List<Medicine>> lowStock(@RequestParam(defaultValue = "10") int threshold) {
        return ResponseEntity.ok(medicineService.getLowStockMedicines(threshold));
    }

    @GetMapping("/expired")
    public ResponseEntity<List<Medicine>> expired() {
        return ResponseEntity.ok(medicineService.getExpiredMedicines());
    }
}
