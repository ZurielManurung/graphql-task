package org.example.graphqltask.repository.pgsql;

import org.example.graphqltask.domain.Brand;
import org.example.graphqltask.domain.Type;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface TypeRepository extends JpaRepository<Type, UUID> {

    Optional<Type> findByName(String name);

}
