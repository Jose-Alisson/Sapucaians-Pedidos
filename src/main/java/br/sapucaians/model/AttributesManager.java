package br.sapucaians.model;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.Filter;
import org.hibernate.annotations.Where;

import java.util.List;

import static jakarta.persistence.CascadeType.*;
import static jakarta.persistence.CascadeType.REMOVE;

@Entity
@Table(name = "at_manager")
@Data
public class AttributesManager {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private int min;

    private int max;

    @OneToMany(cascade = ALL, fetch = FetchType.EAGER)
    @JoinTable(
            name = "manager_attributes", // tabela intermediária
            joinColumns = @JoinColumn(name = "manager_id"), // FK para AttributesManager
            inverseJoinColumns = @JoinColumn(name = "attribute_id") // FK para Attributes
    )
    @Filter(name = "atributesList", condition = "is_disabled == false")
    private List<Attributes> atributesList;
}
