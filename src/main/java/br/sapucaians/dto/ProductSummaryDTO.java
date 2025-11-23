package br.sapucaians.dto;

import br.sapucaians.model.AttributesManager;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductSummaryDTO {

    private Long id;

    private String name;

    private String photoUrl;

    private String description;

    private String category;

    private double price;

    private List<AtributesManagerDetailDTO> managers;

    private boolean visible;

    private boolean available;

    //private boolean isDisabled;
}
