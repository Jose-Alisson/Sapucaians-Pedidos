package br.sapucaians.dto;

import br.sapucaians.enums.PaymentMethod;
import br.sapucaians.enums.PaymentStatus;
import br.sapucaians.generator.SapucaiansId;
import com.fasterxml.jackson.databind.JsonNode;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentDetailDTO {

    private String id;

    private PaymentMethod method;

    private BigDecimal value;

    private PaymentStatus status;

    private JsonNode moreData;
}
