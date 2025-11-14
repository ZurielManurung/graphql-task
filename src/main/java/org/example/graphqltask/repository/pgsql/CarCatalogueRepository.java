package org.example.graphqltask.repository.pgsql;

import org.example.graphqltask.domain.CarCatalogue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CarCatalogueRepository extends JpaRepository<CarCatalogue, UUID> {
}
