package com.estudo.gerentarefa.service;

import com.estudo.gerentarefa.dto.AtualizarTarefaRequestDTO;
import com.estudo.gerentarefa.dto.TarefaRequestDTO;
import com.estudo.gerentarefa.dto.TarefaResponseDTO;
import com.estudo.gerentarefa.entity.TarefaEntity;
import com.estudo.gerentarefa.mapper.TarefaMapper;
import com.estudo.gerentarefa.repository.TarefaRepository;
import com.estudo.gerentarefa.validator.TarefaValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TarefaService {

    @Autowired
    private TarefaValidator validator;

    @Autowired
    private TarefaMapper tarefaMapper;

    @Autowired
    private TarefaRepository tarefaRepository;

    public List<String> criarTarefa(TarefaRequestDTO dto) {
        List<String> mensagemErro = validator.validaTarefa(dto);
        String mensagemSucesso   = "Tarefa salva com sucesso!";

        return salvaTarefa(mensagemErro, dto, mensagemSucesso);

    }

    public List<TarefaResponseDTO> listar() {
        List<TarefaEntity> entities = tarefaRepository.findAll();

        return tarefaMapper.paraListaDTO(entities);
    }

    public TarefaResponseDTO recuperarPorId(Long idTarefa) {
        TarefaEntity entity = tarefaRepository.findById(idTarefa).orElse(null);

        if(entity == null) {
            return null;
        }

        return tarefaMapper.paraDTO(entity);
    }

    public String deletarTarefa(Long idTarefa) {
        TarefaEntity entity = tarefaRepository.findById(idTarefa).orElse(null);

        if(entity == null){
            return "tarefa não encontrada";
        }

        tarefaRepository.delete(entity);
        return "Tarefa deletada com sucesso!";
    }

    public List<String> atualizarTarefa(AtualizarTarefaRequestDTO dto) {
        List<String> mensagemErro = validator.validarAtualizarTarefa(dto);
        String mensagemSucesso = "Tarefa atualizada com sucesso!";

        return salvaTarefa(mensagemErro, dto, mensagemSucesso);
    }

    private List<String> salvaTarefa(List<String> mensagemErro, TarefaRequestDTO dto, String mensagemSucesso) {
        if (!mensagemErro.isEmpty()) {
            return mensagemErro;
        }

        TarefaEntity entity = dto instanceof AtualizarTarefaRequestDTO
                ? tarefaMapper.paraEntity((AtualizarTarefaRequestDTO) dto)
                : tarefaMapper.paraEntity(dto);

        tarefaRepository.save(entity);

        return List.of(mensagemSucesso);
    }
}
