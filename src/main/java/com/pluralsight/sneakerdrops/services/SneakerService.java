package com.pluralsight.sneakerdrops.services;

import com.pluralsight.sneakerdrops.data.BrandRepository;
import com.pluralsight.sneakerdrops.data.SneakerRepository;
import com.pluralsight.sneakerdrops.models.Brand;
import com.pluralsight.sneakerdrops.models.Sneaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class SneakerService {

    private final SneakerRepository sneakerRepository;
    private final BrandRepository brandRepository;

    @Autowired
    public SneakerService(SneakerRepository sneakerRepository, BrandRepository brandRepository) {
        this.sneakerRepository = sneakerRepository;
        this.brandRepository = brandRepository;
    }

    public List<Sneaker> listAll() {
        return sneakerRepository.findAll();
    }

    public List<Sneaker> search(String model, Double minPrice, Double maxPrice, Integer year, String brand) {
        return sneakerRepository.findAll().stream()
                .filter(s -> model == null || s.getModel().toLowerCase().contains(model.toLowerCase()))
                .filter(s -> minPrice == null || s.getPrice() >= minPrice)
                .filter(s -> maxPrice == null || s.getPrice() <= maxPrice)
                .filter(s -> year == null || s.getReleaseYear() == year)
                .filter(s -> brand == null || s.getBrand().getName().equalsIgnoreCase(brand))
                .toList();
    }

    public Sneaker createSneaker(Sneaker sneaker) {
        sneaker.setId(null);
        sneaker.setBrand(resolveBrand(sneaker));
        return sneakerRepository.save(sneaker);
    }

    public Sneaker updateGame(long id, Sneaker updated) {
        Sneaker existing = findById(id);
        if (existing == null) return null;

        existing.setModel(updated.getModel());
        existing.setPrice(updated.getPrice());
        existing.setReleaseYear(updated.getReleaseYear());
        existing.setBrand(resolveBrand(updated));

        return sneakerRepository.save(existing);
    }

    public void delete(long id) {
        if (!sneakerRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No sneaker found with id: " + id);
        }
        sneakerRepository.deleteById(id);
    }

    private Brand resolveBrand(Sneaker sneaker) {
        if (sneaker.getBrand() == null || sneaker.getBrand().getId() == null) return null;
        return brandRepository.findById(sneaker.getBrand().getId()).orElse(null);
    }

    public Sneaker findById(long id) {
        return sneakerRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No sneaker found with id: " + id));
    }


}
