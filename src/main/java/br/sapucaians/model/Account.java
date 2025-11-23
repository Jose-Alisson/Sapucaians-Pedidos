package br.sapucaians.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.Set;

@Entity(name = "accounts")
@Builder
@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    private String password;

    private String role;

    @ElementCollection
    @CollectionTable(
            name = "user_authorities",          // Nome da tabela de armazenamento
            joinColumns = @JoinColumn(name = "authorities_id")  // Chave estrangeira
    )
    private Set<String> authorities;
}
