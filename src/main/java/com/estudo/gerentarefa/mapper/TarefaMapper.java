package com.estudo.gerentarefa.mapper;

import com.estudo.gerentarefa.dto.AtualizarTarefaRequestDTO;
import com.estudo.gerentarefa.dto.TarefaRequestDTO;
import com.estudo.gerentarefa.dto.TarefaResponseDTO;
import com.estudo.gerentarefa.entity.TarefaEntity;
import com.estudo.gerentarefa.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class TarefaMapper {

    @Autowired
    private TarefaRepository tarefaRepository;

    public TarefaEntity paraEntity(TarefaRequestDTO dto) {

        TarefaEntity tarefaEntity = new TarefaEntity();

        setDadosTarefas(dto, tarefaEntity);
        tarefaEntity.setDataCriacao(LocalDateTime.now());

        return tarefaEntity;
    }

    public TarefaEntity paraEntity(AtualizarTarefaRequestDTO dto){

        TarefaEntity tarefaEntity = tarefaRepository.findById(dto.getId()).orElse(null);

        setDadosTarefas(dto, tarefaEntity);

        return tarefaEntity;
    }

    private void setDadosTarefas(TarefaRequestDTO dto, TarefaEntity tarefaEntity) {
        tarefaEntity.setTitulo(dto.getTitulo());
        tarefaEntity.setDescricao(dto.getDescricao());
        tarefaEntity.setDataTarefa(dto.getDataTarefa());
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
