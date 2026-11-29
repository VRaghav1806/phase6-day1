package com.example.pharmacy.service;

import com.example.pharmacy.model.Medicine;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class MedicineService {

    // Data is stored in memory (lost when the app stops)
    private final List<Medicine> medicines = new ArrayList<>();
    private long nextId = 1;

    // CREATE
    public Medicine addMedicine(Medicine medicine) {
        medicine.setId(nextId);
        nextId++;
        medicines.add(medicine);
        return medicine;
    }

    // READ ALL
    public List<Medicine> getAllMedicines() {
        return medicines;
    }

    // READ ONE (returns null if not found)
    public Medicine getMedicineById(Long id) {
        for (Medicine m : medicines) {
            if (m.getId().equals(id)) {
                return m;
            }
        }
        return null;
    }

    // UPDATE (returns null if not found)
    public Medicine updateMedicine(Long id, Medicine updated) {
        Medicine existing = getMedicineById(id);
        if (existing == null) {
            return null;
        }
        existing.setName(updated.getName());
        existing.setManufacturer(updated.getManufacturer());
        existing.setPrice(updated.getPrice());
        existing.setQuantity(updated.getQuantity());
        existing.setExpiryDate(updated.getExpiryDate());
        return existing;
    }

    // DELETE (returns false if not found)
    public boolean deleteMedicine(Long id) {
        for (int i = 0; i < medicines.size(); i++) {
            if (medicines.get(i).getId().equals(id)) {
                medicines.remove(i);
                return true;
            }
        }
        return false;
    }

    // SEARCH by name
    public List<Medicine> searchByName(String keyword) {
        List<Medicine> result = new ArrayList<>();
        for (Medicine m : medicines) {
            if (m.getName().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(m);
            }
        }
        return result;
    }

    // LOW STOCK
    public List<Medicine> getLowStockMedicines(int threshold) {
        List<Medicine> result = new ArrayList<>();
        for (Medicine m : medicines) {
            if (m.getQuantity() <= threshold) {
                result.add(m);
            }
        }
        return result;
    }

    // EXPIRED
    public List<Medicine> getExpiredMedicines() {
        List<Medicine> result = new ArrayList<>();
        LocalDate today = LocalDate.now();
        for (Medicine m : medicines) {
            if (m.getExpiryDate() != null && m.getExpiryDate().isBefore(today)) {
                result.add(m);
            }
        }
        return result;
    }
}
