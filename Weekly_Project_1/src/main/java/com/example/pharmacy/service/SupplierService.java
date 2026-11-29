package com.example.pharmacy.service;

import com.example.pharmacy.model.Supplier;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SupplierService {

    // Data is stored in memory (lost when the app stops)
    private final List<Supplier> suppliers = new ArrayList<>();
    private long nextId = 1;

    // CREATE
    public Supplier addSupplier(Supplier supplier) {
        supplier.setId(nextId);
        nextId++;
        suppliers.add(supplier);
        return supplier;
    }

    // READ ALL
    public List<Supplier> getAllSuppliers() {
        return suppliers;
    }

    // READ ONE (returns null if not found)
    public Supplier getSupplierById(Long id) {
        for (Supplier s : suppliers) {
            if (s.getId().equals(id)) {
                return s;
            }
        }
        return null;
    }

    // UPDATE (returns null if not found)
    public Supplier updateSupplier(Long id, Supplier updated) {
        Supplier existing = getSupplierById(id);
        if (existing == null) {
            return null;
        }
        existing.setName(updated.getName());
        existing.setPhone(updated.getPhone());
        existing.setEmail(updated.getEmail());
        existing.setAddress(updated.getAddress());
        return existing;
    }

    // DELETE (returns false if not found)
    public boolean deleteSupplier(Long id) {
        for (int i = 0; i < suppliers.size(); i++) {
            if (suppliers.get(i).getId().equals(id)) {
                suppliers.remove(i);
                return true;
            }
        }
        return false;
    }

    // SEARCH by name
    public List<Supplier> searchByName(String keyword) {
        List<Supplier> result = new ArrayList<>();
        for (Supplier s : suppliers) {
            if (s.getName().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(s);
            }
        }
        return result;
    }
}
