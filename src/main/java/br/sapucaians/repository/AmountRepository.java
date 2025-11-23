package br.sapucaians.repository;

import br.sapucaians.model.Amount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AmountRepository extends JpaRepository<Amount, String> {
}
