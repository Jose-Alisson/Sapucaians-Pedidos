package br.sapucaians.repository;

import br.sapucaians.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {

    @Query(value = "select * from account where user = ?1", nativeQuery = true)
    Optional<Account> findByUser(String user);

    @Query(value = "select id from account where user = ?1", nativeQuery = true)
    Long getIdByUserName(String user);
}
