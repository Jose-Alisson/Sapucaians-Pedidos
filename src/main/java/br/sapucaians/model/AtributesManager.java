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
public class AtributesManager {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private int min;

    private int max;

    @OneToMany(cascade = {PERSIST, MERGE, DETACH, REMOVE}, fetch = FetchType.EAGER)
    @Filter(name = "atributesList", condition = "is_disabled == false")
    private List<Atributes> atributesList;
}
