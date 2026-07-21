package com.estudo.gerentarefa.mapper;

import com.estudo.gerentarefa.dto.TarefaDTO;
import com.estudo.gerentarefa.entity.TarefaEntity;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class TarefaMapper {

    public TarefaEntity paraEntity(TarefaDTO dto) {

        TarefaEntity tarefaEntity = new TarefaEntity();

        tarefaEntity.setTitulo(dto.getTitulo());
        tarefaEntity.setDescricao(dto.getDescricao());
        tarefaEntity.setDataTarefa(dto.getDataTarefa());
        tarefaEntity.setDataCriacao(LocalDateTime.now());

        return tarefaEntity;
    }
}
