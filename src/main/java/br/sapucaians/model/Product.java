package br.sapucaians.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

import static jakarta.persistence.CascadeType.*;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String photoUrl;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String category;

    private double price;

    private boolean visible;

    private boolean available;

    @OneToMany(cascade = ALL, fetch = FetchType.EAGER)
    private List<AtributesManager> managers;

    private boolean isDisabled;
}
