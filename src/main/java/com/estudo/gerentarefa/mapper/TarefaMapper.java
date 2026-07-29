package com.estudo.gerentarefa.mapper;

import com.estudo.gerentarefa.dto.TarefaRequestDTO;
import com.estudo.gerentarefa.dto.TarefaResponseDTO;
import com.estudo.gerentarefa.entity.TarefaEntity;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class TarefaMapper {

    public TarefaEntity paraEntity(TarefaRequestDTO dto) {

        TarefaEntity tarefaEntity = new TarefaEntity();

        tarefaEntity.setTitulo(dto.getTitulo());
        tarefaEntity.setDescricao(dto.getDescricao());
        tarefaEntity.setDataTarefa(dto.getDataTarefa());
        tarefaEntity.setDataCriacao(LocalDateTime.now());

        return tarefaEntity;
    }

    public List<TarefaResponseDTO> paraListaDTO(List<TarefaEntity> entities) {
        return entities.stream().map(this::paraDTO).collect(Collectors.toList());
    }

    public TarefaResponseDTO paraDTO(TarefaEntity entity) {
        TarefaResponseDTO dto = new TarefaResponseDTO();

        dto.setId(entity.getId());
        dto.setTitulo(entity.getTitulo());
        dto.setDescricao(entity.getDescricao());
        dto.setDataTarefa(entity.getDataTarefa());
        dto.setDataCriacao(entity.getDataCriacao());

        return dto;
    }
}
