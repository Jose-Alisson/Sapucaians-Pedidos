package br.sapucaians.repository;

import br.sapucaians.model.Delivery;
import br.sapucaians.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface DeliveryRepository extends JpaRepository<Delivery, Long> {
    @Query(value = "select * from deliveries o where date(o.date_creation) = date(?1)", nativeQuery = true)
    List<Order> getAllByDate(String date);
}
