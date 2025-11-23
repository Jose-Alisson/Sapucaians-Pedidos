package br.sapucaians.dto;

import br.sapucaians.enums.OrderStatus;
import br.sapucaians.model.Amount;
import com.fasterxml.jackson.databind.JsonNode;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderDetailDTO {

    private Long id;

    private String dateCreation;

    private List<AmountDetailDTO> amounts;

    private PaymentDetailDTO payment;

    private JsonNode address;

    private JsonNode profile;

    private OrderStatus status;
}
