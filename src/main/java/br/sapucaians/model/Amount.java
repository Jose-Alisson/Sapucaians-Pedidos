package br.sapucaians.model;

import br.sapucaians.generator.SapucaiansId;
import jakarta.persistence.Entity;
import lombok.Data;


import jakarta.persistence.*;

import java.io.Serializable;
import java.util.List;

@Entity
@Data
@Table(name = "amounts")
public class Amount implements Serializable {

    @Id
    @SapucaiansId
    private String Id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "product_id")
    private Product product;

    private int quantity;

    private String observation;

    @ManyToMany(fetch = FetchType.EAGER)
    private List<Attributes> atributes;
}
