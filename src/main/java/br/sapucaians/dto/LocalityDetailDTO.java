package br.sapucaians.dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
public class LocalityDetailDTO {

    private Long id;

    private String name;

    private double price;
}
