package br.sapucaians.dto;

import br.sapucaians.model.Attributes;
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

    private String Id;

    private ProductSummaryDTO product;

    private int quantity;

    private String observation;

    private List<Attributes> atributes;
}
