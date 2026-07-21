package com.estudo.gerentarefa.service;

import com.estudo.gerentarefa.dto.TarefaDTO;
import com.estudo.gerentarefa.entity.TarefaEntity;
import com.estudo.gerentarefa.mapper.TarefaMapper;
import com.estudo.gerentarefa.repository.TarefaRepository;
import com.estudo.gerentarefa.validator.TarefaValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class TarefaService {

    @Autowired
    private TarefaValidator validator;

    @Autowired
    private TarefaMapper tarefaMapper;

    @Autowired
    private TarefaRepository tarefaRepository;

    public List<String> criarTarefa(TarefaDTO dto) {
        List<String> mensagemErro = validator.validaTerra(dto);

        if(!mensagemErro.isEmpty()){
            return mensagemErro;
        }

        TarefaEntity novaEntity = tarefaMapper.paraEntity(dto);

        tarefaRepository.save(novaEntity);

        return List.of("Tarefa salva com sucesso!");

    }
}
