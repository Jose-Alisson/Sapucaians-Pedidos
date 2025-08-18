package br.sapucaians.repository;

import br.sapucaians.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query(value = "select * from product where lower(name) like lower(concat('%', ?1, '%')) and visible >= ?2 and is_disabled = 0", nativeQuery = true)
    List<Product> search(String s, boolean visible);

    @Modifying
    @Query(value = "update product set is_disabled = 1 where id = ?1",  nativeQuery = true)
    void setDisable(Long id);

    @Query(value = "select * from product where is_disabled = 0", nativeQuery = true)
    List<Product> findAllNoDisabled();

    @Query(value = "select * from product where is_disabled = 0 and visible = 1", nativeQuery = true)
    List<Product> findAllNoDisabledAndVisible();
}
