package br.sapucaians.model;

import br.sapucaians.enums.PaymentMethod;
import br.sapucaians.enums.PaymentStatus;
import br.sapucaians.generator.SapucaiansId;
import br.sapucaians.types.JsonNodeConverter;
import com.fasterxml.jackson.databind.JsonNode;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import org.hibernate.annotations.Type;

import java.io.Serializable;
import java.math.BigDecimal;

@Entity
@Table(name = "payments")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Payment implements Serializable {

    @Id
    @SapucaiansId
    private String id;

    @Enumerated(EnumType.STRING)
    private PaymentMethod method;

    private BigDecimal value;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

//    @Convert(converter = JsonNodeConverter.class)
    @Column(columnDefinition = "jsonb")
    private JsonNode moreData;
}
