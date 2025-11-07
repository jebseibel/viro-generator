package com.xpansiv.virogenerator.repository;

import com.xpansiv.virogenerator.model.Generator;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface GeneratorRepository extends JpaRepository<Generator, Long> {

    Optional<Generator> findByExternalId(String externalId);

    List<Generator> findByCountry(String country);

    List<Generator> findByType(String type);

    List<Generator> findByStatus(String status);

    List<Generator> findByNameContainingIgnoreCase(String name);

    boolean existsByExternalId(String externalId);
}
