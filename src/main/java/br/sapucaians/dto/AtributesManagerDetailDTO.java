package br.sapucaians.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AtributesManagerDetailDTO {

    private Long id;

    private String name;

    private int min;

    private int max;

    private List<AtributeDetailDTO> atributesList;
}
