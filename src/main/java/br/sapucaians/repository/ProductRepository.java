package br.sapucaians.repository;

import br.sapucaians.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query(value = "select * from products where lower(name) like lower(concat('%', ?1, '%')) and visible = true and is_disabled = false", nativeQuery = true)
    List<Product> search(String s, boolean visible);

    @Modifying
    @Query(value = "update products set is_disabled = true where id = ?1",  nativeQuery = true)
    void setDisable(Long id);

    @Query(value = "select * from products where is_disabled = false", nativeQuery = true)
    List<Product> findAllNoDisabled();

    @Query(value = "select * from products where is_disabled = false and visible = true", nativeQuery = true)
    List<Product> findAllNoDisabledAndVisible();
}
