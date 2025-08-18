package br.sapucaians.model;

import br.sapucaians.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "orders")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "date_creation")
    private LocalDateTime dateCreation;

    @OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Amount> amounts;

    @Column(columnDefinition = "JSON")
    private String payment;

    @Column(columnDefinition = "JSON")
    private String address;

    @Column(columnDefinition = "JSON")
    private String profile;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;
}
