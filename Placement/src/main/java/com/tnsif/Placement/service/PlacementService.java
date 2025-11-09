package com.tnsif.Placement.service;

import com.tnsif.Placement.entity.Placement;
import com.tnsif.Placement.repository.PlacementRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlacementService {

    private final PlacementRepository placementRepository;

    public PlacementService(PlacementRepository placementRepository) {
        this.placementRepository = placementRepository;
    }

    public List<Placement> getAllPlacements() {
        return placementRepository.findAll();
    }

    public Optional<Placement> getPlacementById(Long id) {
        return placementRepository.findById(id);
    }

    public Placement addPlacement(Placement placement) {
        return placementRepository.save(placement);
    }

    public Placement updatePlacement(Long id, Placement updatedPlacement) {
        return placementRepository.findById(id).map(existing -> {
            existing.setName(updatedPlacement.getName());
            existing.setCollege(updatedPlacement.getCollege());
            existing.setQualification(updatedPlacement.getQualification());
            existing.setYear(updatedPlacement.getYear());
            existing.setCompany(updatedPlacement.getCompany());
            existing.setDate(updatedPlacement.getDate());
            existing.setCertificate(updatedPlacement.getCertificate());
            return placementRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Placement not found with id: " + id));
    }

    public void deletePlacement(Long id) {
        placementRepository.deleteById(id);
    }
}
