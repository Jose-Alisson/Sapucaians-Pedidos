package br.sapucaians.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.Data;


import jakarta.persistence.*;

import java.util.List;

@Entity
@Data
public class Amount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "product_id")
    private Product product;

    private int quantity;

    private String observation;

    @ManyToMany(fetch = FetchType.EAGER)
    private List<Atributes> atributes;
}
