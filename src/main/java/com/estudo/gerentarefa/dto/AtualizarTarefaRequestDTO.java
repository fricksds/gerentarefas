package com.estudo.gerentarefa.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data

public class AtualizarTarefaRequestDTO extends TarefaRequestDTO{
    private long id;
}
