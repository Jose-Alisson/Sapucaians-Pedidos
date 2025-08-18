package br.sapucaians.repository;

import br.sapucaians.model.Locality;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface LocalityRepository extends JpaRepository<Locality, Long> {

    @Query(value = "select * from localidades a where lower(a.name) = lower(?1)", nativeQuery = true)
    Optional<Locality> findByName(String name);

    @Query(value = "select price from localities where id=?1", nativeQuery = true)
    Double getPriceById(Long id);

    @Query(value = "select price from localities a where lower(a.name) = lower(?1)", nativeQuery = true)
    Double getPriceByName(String name);
}
