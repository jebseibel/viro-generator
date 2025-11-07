package com.xpansiv.virogenerator.service;

import com.xpansiv.virogenerator.dto.GeneratorDTO;
import com.xpansiv.virogenerator.model.Generator;
import com.xpansiv.virogenerator.repository.GeneratorRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
@Transactional
public class GeneratorService {

    private final GeneratorRepository generatorRepository;
    private final XpansivApiService xpansivApiService;

    @Autowired
    public GeneratorService(GeneratorRepository generatorRepository, XpansivApiService xpansivApiService) {
        this.generatorRepository = generatorRepository;
        this.xpansivApiService = xpansivApiService;
    }

    /**
     * Sync generators from Xpansiv API to local database
     */
    public List<Generator> syncGeneratorsFromApi() {
        log.info("Starting sync of generators from Xpansiv API");

        List<GeneratorDTO> dtos = xpansivApiService.fetchGeneratorsFromApi();
        List<Generator> savedGenerators = dtos.stream()
                .map(this::convertAndSaveGenerator)
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toList());

        log.info("Successfully synced {} generators", savedGenerators.size());
        return savedGenerators;
    }

    private Optional<Generator> convertAndSaveGenerator(GeneratorDTO dto) {
        try {
            // Check if generator already exists
            if (dto.getExternalId() != null && generatorRepository.existsByExternalId(dto.getExternalId())) {
                Optional<Generator> existingGenerator = generatorRepository.findByExternalId(dto.getExternalId());
                if (existingGenerator.isPresent()) {
                    Generator generator = existingGenerator.get();
                    updateGeneratorFromDTO(generator, dto);
                    return Optional.of(generatorRepository.save(generator));
                }
            }

            Generator generator = convertDTOToEntity(dto);
            return Optional.of(generatorRepository.save(generator));
        } catch (Exception e) {
            log.error("Error saving generator: {}", e.getMessage(), e);
            return Optional.empty();
        }
    }

    /**
     * Get all generators
     */
    public List<Generator> getAllGenerators() {
        return generatorRepository.findAll();
    }

    /**
     * Get generator by ID
     */
    public Optional<Generator> getGeneratorById(Long id) {
        return generatorRepository.findById(id);
    }

    /**
     * Create a new generator
     */
    public Generator createGenerator(Generator generator) {
        return generatorRepository.save(generator);
    }

    /**
     * Update an existing generator
     */
    public Optional<Generator> updateGenerator(Long id, Generator generatorDetails) {
        return generatorRepository.findById(id)
                .map(generator -> {
                    updateGeneratorFields(generator, generatorDetails);
                    return generatorRepository.save(generator);
                });
    }

    /**
     * Delete a generator
     */
    public boolean deleteGenerator(Long id) {
        return generatorRepository.findById(id)
                .map(generator -> {
                    generatorRepository.delete(generator);
                    return true;
                })
                .orElse(false);
    }

    /**
     * Search generators by various criteria
     */
    public List<Generator> searchGeneratorsByName(String name) {
        return generatorRepository.findByNameContainingIgnoreCase(name);
    }

    public List<Generator> getGeneratorsByCountry(String country) {
        return generatorRepository.findByCountry(country);
    }

    public List<Generator> getGeneratorsByType(String type) {
        return generatorRepository.findByType(type);
    }

    public List<Generator> getGeneratorsByStatus(String status) {
        return generatorRepository.findByStatus(status);
    }

    /**
     * Helper method to convert DTO to Entity
     */
    private Generator convertDTOToEntity(GeneratorDTO dto) {
        Generator generator = new Generator();
        generator.setExternalId(dto.getExternalId());
        generator.setName(dto.getName());
        generator.setType(dto.getType());
        generator.setTechnology(dto.getTechnology());
        generator.setCapacity(dto.getCapacity());
        generator.setCapacityUnit(dto.getCapacityUnit());
        generator.setCountry(dto.getCountry());
        generator.setState(dto.getState());
        generator.setCity(dto.getCity());
        generator.setAddress(dto.getAddress());
        generator.setLatitude(dto.getLatitude());
        generator.setLongitude(dto.getLongitude());
        generator.setStatus(dto.getStatus());
        generator.setRegistryId(dto.getRegistryId());
        generator.setCertificationStatus(dto.getCertificationStatus());
        generator.setDescription(dto.getDescription());
        generator.setCommissionDate(dto.getCommissionDate());
        return generator;
    }

    /**
     * Helper method to update generator from DTO
     */
    private void updateGeneratorFromDTO(Generator generator, GeneratorDTO dto) {
        if (dto.getName() != null) generator.setName(dto.getName());
        if (dto.getType() != null) generator.setType(dto.getType());
        if (dto.getTechnology() != null) generator.setTechnology(dto.getTechnology());
        if (dto.getCapacity() != null) generator.setCapacity(dto.getCapacity());
        if (dto.getCapacityUnit() != null) generator.setCapacityUnit(dto.getCapacityUnit());
        if (dto.getCountry() != null) generator.setCountry(dto.getCountry());
        if (dto.getState() != null) generator.setState(dto.getState());
        if (dto.getCity() != null) generator.setCity(dto.getCity());
        if (dto.getAddress() != null) generator.setAddress(dto.getAddress());
        if (dto.getLatitude() != null) generator.setLatitude(dto.getLatitude());
        if (dto.getLongitude() != null) generator.setLongitude(dto.getLongitude());
        if (dto.getStatus() != null) generator.setStatus(dto.getStatus());
        if (dto.getRegistryId() != null) generator.setRegistryId(dto.getRegistryId());
        if (dto.getCertificationStatus() != null) generator.setCertificationStatus(dto.getCertificationStatus());
        if (dto.getDescription() != null) generator.setDescription(dto.getDescription());
        if (dto.getCommissionDate() != null) generator.setCommissionDate(dto.getCommissionDate());
    }

    /**
     * Helper method to update generator fields
     */
    private void updateGeneratorFields(Generator generator, Generator details) {
        if (details.getName() != null) generator.setName(details.getName());
        if (details.getType() != null) generator.setType(details.getType());
        if (details.getTechnology() != null) generator.setTechnology(details.getTechnology());
        if (details.getCapacity() != null) generator.setCapacity(details.getCapacity());
        if (details.getCapacityUnit() != null) generator.setCapacityUnit(details.getCapacityUnit());
        if (details.getCountry() != null) generator.setCountry(details.getCountry());
        if (details.getState() != null) generator.setState(details.getState());
        if (details.getCity() != null) generator.setCity(details.getCity());
        if (details.getAddress() != null) generator.setAddress(details.getAddress());
        if (details.getLatitude() != null) generator.setLatitude(details.getLatitude());
        if (details.getLongitude() != null) generator.setLongitude(details.getLongitude());
        if (details.getStatus() != null) generator.setStatus(details.getStatus());
        if (details.getRegistryId() != null) generator.setRegistryId(details.getRegistryId());
        if (details.getCertificationStatus() != null) generator.setCertificationStatus(details.getCertificationStatus());
        if (details.getDescription() != null) generator.setDescription(details.getDescription());
        if (details.getCommissionDate() != null) generator.setCommissionDate(details.getCommissionDate());
    }
}
