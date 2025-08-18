package br.sapucaians.dto;

import br.sapucaians.model.Atributes;
import br.sapucaians.model.Product;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AmountDetailDTO {

    private Long Id;

    private ProductSummaryDTO product;

    private int quantity;

    private String observation;

    private List<Atributes> atributes;
}
